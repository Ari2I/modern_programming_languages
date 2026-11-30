package practice_4;

public class Vector2D {
    private final double x1;
    private final double y1;
    private final double x2;
    private final double y2;

    public Vector2D(double x1, double y1, double x2, double y2) {
        this.x1 = x1;
        this.y1 = y1;
        this.x2 = x2;
        this.y2 = y2;
    }

    public double getDx() {
        return x2 - x1;
    }

    public double getDy() {
        return y2 - y1;
    }

    public Vector2D add(Vector2D other) {
        double dx = getDx() + other.getDx();
        double dy = getDy() + other.getDy();
        return new Vector2D(x1, y1, x1 + dx, y1 + dy);
    }

    public double dot(Vector2D other) {
        double productX = getDx() * other.getDx();
        double productY = getDy() * other.getDy();
        return productX + productY;
    }

    public Vector2D multiply(double number) {
        double dx = getDx() * number;
        double dy = getDy() * number;
        return new Vector2D(x1, y1, x1 + dx, y1 + dy);
    }

    public double length() {
        double dx = getDx();
        double dy = getDy();
        return Math.hypot(dx, dy);
    }

    @Override
    public String toString() {
        return "(" + x1 + ", " + y1 + "), (" + x2 + ", " + y2 + ")";
    }

    public static void main(String[] args) {
        Vector2D a = new Vector2D(1, 2, 4, 6);
        Vector2D b = new Vector2D(5, 1, 7, 4);

        Vector2D sum = a.add(b);
        double dotProduct = a.dot(b);
        Vector2D doubled = a.multiply(2);
        double length = a.length();

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + sum);
        System.out.println("a dot b = " + dotProduct);
        System.out.println("a * 2 = " + doubled);
        System.out.println("Length of a = " + length);
    }
}

