package org.example.test1.service;

import org.example.test1.entity.Product;
import org.example.test1.entity.Report;
import org.example.test1.entity.ReposrtStatus;
import org.example.test1.exception.MyException;
import org.example.test1.repository.ProductRepository;
import org.example.test1.repository.ReportRepository;
import org.example.test1.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.concurrent.CompletableFuture;

@Service
public class ReportService {
    @Autowired
    private ReportRepository reportRepository;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private ProductRepository productRepository;

    public String getReportContent(Long id) {
        return reportRepository.findById(id)
                .map(Report::getContent)
                .orElse("Report is not find!");
    }

    public Long createReport() {
        Report report = new Report();
        report.setStatus(ReposrtStatus.CREATED);
        report.setContent("");
        Report createReport = reportRepository.save(report);
        return createReport.getId();
    }

    public CompletableFuture<Void> generateReport(Long id) {
        Report report = reportRepository.findById(id)
                .orElseThrow(() -> new MyException("Отчет не найден."));

        long startTotal = System.currentTimeMillis();

        CompletableFuture<Integer> usersFuture = CompletableFuture.supplyAsync(() -> {
            long start = System.currentTimeMillis();
            int count = (int) userRepository.count();
            long duration = System.currentTimeMillis() - start;
            System.out.println("Users count: " + count + "(time " + duration + " ms)");
            return count;
        });

        CompletableFuture<List<Product>> productsFuture = CompletableFuture.supplyAsync(() -> {
            long start = System.currentTimeMillis();
            List<Product> productList = productRepository.findAll();
            long duration = System.currentTimeMillis() - start;
            System.out.println("Products count: " + productList.size() + "(time " + duration + " ms)");
            return productList;
        });

        return CompletableFuture.allOf(usersFuture, productsFuture)
                .thenAccept(e -> {
                    try {
                        int userCount = usersFuture.join();
                        List<Product> productList = productsFuture.join();
                        long totalTime = System.currentTimeMillis() - startTotal;

                        StringBuilder html = new StringBuilder();
                        html.append("<h1>Отчет по приложению</h1>");
                        html.append("<p>Количество пользователей: ").append(userCount).append("</p>");
                        html.append("<h2>Продукты:</h2>");
                        html.append("<table border='1'><tr><th>ID</th><th>Название</th><th>Цена</th></tr>");
                        for (Product p : productList) {
                            html.append("<tr><td>").append(p.getId())
                                    .append("</td><td>").append(p.getName())
                                    .append("</td><td>").append(p.getPrice())
                                    .append("</td></tr>");
                        }
                        html.append("</table>");
                        html.append("<p>Общее время формирования отчета: ").append(totalTime).append(" ms</p>");
                        report.setContent(html.toString());
                        report.setStatus(ReposrtStatus.COMPLETED);
                        reportRepository.save(report);
                    } catch (Exception s) {
                        report.setStatus(ReposrtStatus.ERROR);
                        report.setContent("Ошибка при формировании отчета: " + s.getMessage());
                        reportRepository.save(report);
                    }
                });
    }

    public ReportRepository getReportRepository() {
        return reportRepository;
    }

    public void setReportRepository(ReportRepository reportRepository) {
        this.reportRepository = reportRepository;
    }
}
