package app.entities;

public class MaterialDimensions {

    private final int rafterLength;
    private final int postLength;

    public MaterialDimensions(int rafterLength, int postLength) {
        this.rafterLength = rafterLength;
        this.postLength = postLength;
    }

    public int getRafterLength() {
        return rafterLength;
    }

    public int getPostLength() {
        return postLength;
    }
}
