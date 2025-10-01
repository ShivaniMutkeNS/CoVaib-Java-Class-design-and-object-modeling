import java.util.ArrayList;
import java.util.List;
import java.util.function.Consumer;

abstract class Shape {
    public abstract double area();
}
class Circle extends Shape {
    private final double r;
    public Circle(double r) { this.r = r; }
    @Override public double area() { return Math.PI * r * r; }
    @Override public String toString() { return "Circle("+r+")"; }
}
class Rectangle extends Shape {
    private final double w, h;
    public Rectangle(double w, double h) { this.w=w; this.h=h; }
    @Override public double area() { return w*h; }
    @Override public String toString() { return "Rect("+w+"x"+h+")"; }
}

// Processor using covariance and contravariance with wildcards
public final class ShapeProcessor {
    // Covariance: read from producers of Shape (List<? extends Shape>)
    public static double totalArea(List<? extends Shape> shapes) {
        double sum = 0;
        for (Shape s : shapes) sum += s.area();
        return sum;
    }

    // Contravariance: accept handlers of supertype of Circle
    public static void forEachCircle(List<Circle> circles, Consumer<? super Circle> action) {
        for (Circle c : circles) action.accept(c);
    }

    public static void demo() {
        List<Shape> shapes = new ArrayList<>();
        shapes.add(new Circle(2));
        shapes.add(new Rectangle(3,4));
        System.out.println("Total area: " + totalArea(shapes));

        List<Circle> circles = new ArrayList<>();
        circles.add(new Circle(1));
        circles.add(new Circle(1.5));
        forEachCircle(circles, s -> System.out.println("Circle area=" + s.area()));
    }
}
