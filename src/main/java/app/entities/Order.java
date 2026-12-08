package app.entities;

public class Order {
    private final int id, width, length, height;

    public Order(int id, int width, int length, int height) {
        this.id = id;
        this.width = width;
        this.length = length;
        this.height = height;
    }

    public int getId() {
        return id;
    }

    public int getWidth() {
        return width;
    }

    public int getLength() {
        return length;
    }

    public int getHeight() {
        return height;
    }
}
