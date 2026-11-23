package practice_4;

public class task_1 {
    private double x1;
    private double y1;
    private double x2;
    private double y2;

    public task_1(double x1, double y1, double x2, double y2) {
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

    public task_1 add(task_1 other) {
        double dx = getDx() + other.getDx();
        double dy = getDy() + other.getDy();
        return new task_1(x1, y1, x1 + dx, y1 + dy);
    }

    public double dot(task_1 other) {
        double productX = getDx() * other.getDx();
        double productY = getDy() * other.getDy();
        return productX + productY;
    }

    public task_1 multiply(double number) {
        double dx = getDx() * number;
        double dy = getDy() * number;
        return new task_1(x1, y1, x1 + dx, y1 + dy);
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
        task_1 a = new task_1(1, 2, 4, 6);
        task_1 b = new task_1(5, 1, 7, 4);

        task_1 sum = a.add(b);
        double dotProduct = a.dot(b);
        task_1 doubled = a.multiply(2);
        double length = a.length();

        System.out.println("a = " + a);
        System.out.println("b = " + b);
        System.out.println("a + b = " + sum);
        System.out.println("a dot b = " + dotProduct);
        System.out.println("a * 2 = " + doubled);
        System.out.println("Length of a = " + length);
    }
}

