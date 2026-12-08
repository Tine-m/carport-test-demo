package app.services;

import app.entities.MaterialDimensions;
import app.entities.Order;
import app.exceptions.DatabaseException;
import app.persistence.OrderMapper;

import java.sql.SQLException;
import java.util.NoSuchElementException;

public class OrderService {
    private OrderMapper mapper;
    private CarportValidator validator = new CarportValidator();
    private CarportCalculator calculator = new CarportCalculator();

    public OrderService(OrderMapper mapper) {
        this.mapper = mapper;
    }

    // user story 1
    public Order createOrder(int width, int length, int height) throws DatabaseException {
        if (!validator.isValidWidth(width) || !validator.isValidLength(length) || height <= 0)
            throw new IllegalArgumentException("Ugyldige mål");
        return mapper.insertOrder(new Order(0, width, length, height));
    }

    public Order getOrder(int id) throws DatabaseException {
        Order order = mapper.getOrderById(id);

        if (order == null) {
            throw new NoSuchElementException("Order not found");
        }

        return order;
    }

    // user story 2
    public MaterialDimensions calculateMaterials(Order order) throws DatabaseException {
        int rafterLength = calculator.calculateRafterLength(
                order.getWidth());

        int postLength = calculator.calculatePostLength(
                order.getHeight());

        return new MaterialDimensions(rafterLength, postLength);
    }

}
