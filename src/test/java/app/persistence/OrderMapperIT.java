package app.persistence;

import app.entities.Order;
import app.exceptions.DatabaseException;
import org.junit.jupiter.api.*;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import java.sql.*;
import static org.junit.jupiter.api.Assertions.*;

class OrderMapperIT {
    private static ConnectionPool connectionPool;
    private OrderMapper mapper;

    @BeforeEach
    void setUp() throws SQLException {
        connectionPool = new ConnectionPool(
                "jdbc:postgresql://localhost:15432/carport?currentSchema=test",
                "demo",
                "demo-local"
        );

        mapper = new OrderMapper(connectionPool);
        try (Connection c = connectionPool.getConnection();
             Statement s = c.createStatement()) {
            s.executeUpdate("TRUNCATE TABLE test.orders RESTART IDENTITY");
            s.executeUpdate("""
                    INSERT INTO test.orders (width, length, height)
                    VALUES (420, 480, 240)
                    """);
        }
    }

    @AfterAll
    static void tearDown() {
        if (connectionPool != null) connectionPool.close();
    }

    @Test
    void findExistingOrder() throws DatabaseException {
        Order order = mapper.getOrderById(1);
        assertNotNull(order);
        assertEquals(420, order.getWidth());
        assertEquals(480, order.getLength());
        assertEquals(240, order.getHeight());
    }

    @Test
    void missingOrder() throws DatabaseException {
        Order order = mapper.getOrderById(999);
        assertNull(order);
    }

    @Test
    void insertOrder() throws SQLException, DatabaseException {
        Order order = new Order(0, 420, 480, 270);
        Order saved = mapper.insertOrder(order);
        assertTrue(saved.getId() > 1);
        String sql = """
                SELECT width, length, height
                FROM test.orders
                WHERE id = ?
                """;
        try (Connection c = connectionPool.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setInt(1, saved.getId());
            try (ResultSet rs = ps.executeQuery()) {
                assertTrue(rs.next());
                assertEquals(420, rs.getInt("width"));
                assertEquals(480, rs.getInt("length"));
                assertEquals(270, rs.getInt("height"));
            }
        }
    }

    @ParameterizedTest
    @CsvSource({
            "210, 480",
            "630, 480",
            "241, 480",
            "420, 210",
            "420, 810",
            "420, 241"
    })
    void rejectsInvalidDimensions(int width, int length) {
        DatabaseException error = assertThrows(
                DatabaseException.class,
                () -> mapper.insertOrder(
                        new Order(0, width, length, 240))
        );
        SQLException cause = assertInstanceOf(
                SQLException.class, error.getCause());
        assertEquals("23514", cause.getSQLState());
    }
}
