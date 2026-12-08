package app.persistence;

import app.entities.Order;
import app.exceptions.DatabaseException;

import java.sql.*;
import java.util.Optional;

public class OrderMapper {
    private final ConnectionPool connectionPool;

    public OrderMapper(ConnectionPool connectionPool) {
        this.connectionPool = connectionPool;
    }

    public Order insertOrder(Order order) throws DatabaseException {
        String sql = "INSERT INTO orders (width, length, height) VALUES (?, ?, ?) RETURNING id";

        try (Connection c = connectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {

            ps.setInt(1, order.getWidth());
            ps.setInt(2, order.getLength());
            ps.setInt(3, order.getHeight());

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Order(
                            rs.getInt("id"),
                            order.getWidth(),
                            order.getLength(),
                            order.getHeight()
                    );
                } else {
                    throw new DatabaseException("Could not retrieve order ID");
                }
            }

        } catch (SQLException e) {
            throw new DatabaseException("Could not create order", e);
        }
    }

    public Order getOrderById(int id) throws DatabaseException {
        String sql = "SELECT * FROM orders WHERE id = ?";

        try (Connection connection = connectionPool.getConnection();
             PreparedStatement ps = connection.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return new Order(
                            rs.getInt("id"),
                            rs.getInt("width"),
                            rs.getInt("length"),
                            rs.getInt("height")
                    );
                } else {
                    return null;
                }
            }
        } catch (SQLException e) {
            throw new DatabaseException("Could not retrieve order", e);
        }
    }
}

