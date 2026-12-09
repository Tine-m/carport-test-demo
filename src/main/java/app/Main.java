package app;

import app.config.ThymeleafConfig;
import app.controllers.OrderController;
import app.persistence.*;
import app.services.*;
import io.javalin.Javalin;
import io.javalin.rendering.template.JavalinThymeleaf;

public class Main {
    public static void main(String[] args) {
        String url = "jdbc:postgresql://localhost:15432/carport?currentSchema=test";
        String user = "demo";
        String password = "demo-local";

        if (System.getenv("DEPLOYED") != null) {
            url = String.format(
                    System.getenv("JDBC_CONNECTION_STRING"),
                    System.getenv("JDBC_DB")
            );
            user = System.getenv("JDBC_USER");
            password = System.getenv("JDBC_PASSWORD");
        }

        ConnectionPool connectionPool = new ConnectionPool(url, user, password);
        OrderMapper mapper = new OrderMapper(connectionPool); //dependency injection
        OrderService service = new OrderService(mapper);
        OrderController controller = new OrderController(service);
        Javalin app = Javalin.create(config ->
                config.fileRenderer(
                        new JavalinThymeleaf(ThymeleafConfig.templateEngine())
                )
        );
        controller.registerRoutes(app);
        app.start(7070);
    }
}
