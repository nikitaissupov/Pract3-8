package org.example.test1;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.when;


@SpringBootTest(webEnvironment = SpringBootTest.WebEnvironment.DEFINED_PORT)
public class UserControllerRestTest {
    @BeforeAll
    static void setup() {
        RestAssured.port = 8082;
    }

    @Test
    void createUserReturnCode201() {
        given().contentType(ContentType.JSON)
                .body("{\"name\":\"Ivan\",\"email\":\"ivan@example.com\",\"password\":\"123456\"}")
                .when()
                .post("/create/user")
                .then()
                .statusCode(200);
    }

    @Test
    void getUsersReturnList() {
        when()
                .get("/user")
                .then()
                .statusCode(200)
                .body("_embedded.users", not(empty()));
    }
}
