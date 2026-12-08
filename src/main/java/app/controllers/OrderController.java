package app.controllers;

import app.entities.MaterialDimensions;
import app.entities.Order;
import app.exceptions.DatabaseException;
import app.services.OrderService;
import io.javalin.Javalin;
import io.javalin.http.Context;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Objects;

public class OrderController {

    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    public void registerRoutes(Javalin app) {
        app.get("/", ctx -> form(ctx, "", "", "", ""));
        app.post("/orders", this::create);
        app.get("/orders/{id}", this::showOrder);
    }

    private void form(Context ctx, String width, String length,
                      String height, String error) {

        List<Integer> widths = new ArrayList<>();
        for (int w = 240; w <= 600; w += 30) {
            widths.add(w);
        }

        List<Integer> lengths = new ArrayList<>();
        for (int l = 240; l <= 780; l += 30) {
            lengths.add(l);
        }

        ctx.render("order.html", Map.of(
                "widths", widths,
                "lengths", lengths,
                "width", width,
                "length", length,
                "height", height,
                "error", error
        ));
    }

    private void create(Context ctx) {

        String width = Objects.toString(ctx.formParam("width"), "");
        String length = Objects.toString(ctx.formParam("length"), "");
        String height = Objects.toString(ctx.formParam("height"), "");

        try {
            Order order = service.createOrder(
                    Integer.parseInt(width),
                    Integer.parseInt(length),
                    Integer.parseInt(height)
            );

            ctx.redirect("/orders/" + order.getId());

        } catch (IllegalArgumentException e) {
            ctx.status(400);
            form(ctx, width, length, height,
                    "Vælg gyldig bredde, længde og højde.");

        } catch (DatabaseException e) {
            ctx.status(500);
            form(ctx, width, length, height, e.getMessage());
        }
    }

    private void showOrder(Context ctx) {

        try {
            int id = Integer.parseInt(ctx.pathParam("id"));

            Order order = service.getOrder(id);
            MaterialDimensions materials = service.calculateMaterials(order);

            ctx.render("confirmation.html", Map.of(
                    "order", order,
                    "postLength", materials.getPostLength(),
                    "rafterLength", materials.getRafterLength()
            ));

        } catch (NoSuchElementException | NumberFormatException e) {
            ctx.status(404).result("Forespørgslen findes ikke");

        } catch (DatabaseException e) {
            ctx.status(500).result(e.getMessage());
        }
    }
}