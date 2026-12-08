package app.services;

public class CarportValidator {
    public boolean isValidWidth(int width) {
        return width >= 240 && width <= 600 && width % 30 == 0;
    }

    public boolean isValidLength(int length) {
        return length >= 240 && length <= 780 && length % 30 == 0;
    }
}
