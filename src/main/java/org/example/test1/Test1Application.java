package org.example.test1;

import org.example.test1.entity.User;
import org.example.test1.service.UserService;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Scanner;

@SpringBootApplication
public class Test1Application {
    private static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        var context = SpringApplication.run(Test1Application.class, args);

        //var service = context.getBean(UserService.class);
//        User createUser = createUser(scanner);
//        service.createUser(createUser); // -> создание пользователя
//
//        service.findAllUser().forEach(System.out::println); // -> вывод всех пользователей
//
//        User updateUser = updateUser(scanner);
//        User findUser = service.findUserById(1l); // -> получение пользователя по id
//        service.updateUserById(findUser.getId(), updateUser); // -> получение пользователя по id
//        service.findAllUser().forEach(System.out::println); // -> вывод все пользователей
//
//        service.deleteUserById(findUser.getId()); // -> удаление всех пользователей
//
//        if (service.findAllUser().isEmpty()) {
//            System.out.println("Пользователей нет");
//        } else {
//            service.findAllUser().forEach(System.out::println); // -> вывод всех пользователей
//        }
    }

    private static User updateUser(Scanner scanner) {
        System.out.println("Введите новое имя пользователя:");
        String newName = scanner.nextLine();
        System.out.println("Введите новый email:");
        String newEmail = scanner.nextLine();
        System.out.println("Введите новый пароль:");
        String newPassword = scanner.nextLine();

        return new User(newName, newEmail, newPassword);
    }

    private static User createUser(Scanner scanner) {
        System.out.println("Введите имя:");
        String name = scanner.nextLine();
        System.out.println("Введите email:");
        String email = scanner.nextLine();
        System.out.println("Введите пароль:");
        String password = scanner.nextLine();

        return new User(name, email, password);
    }

}
