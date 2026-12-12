
abstract class Shape {
    private String name;

    public Shape(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public abstract double calculateArea();
}

class Rectangle extends Shape {
    private double length;
    private double width;

    public Rectangle(double length, double width) {
        super("Rectangle");
        this.length = length;
        this.width = width;
    }

    @Override
    public double calculateArea() {
        return length * width;
    }

    public double getLength() {
        return length;
    }

    public double getWidth() {
        return width;
    }
}

class Circle extends Shape {
    private double radius;

    public Circle(double radius) {
        super("Circle");
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    public double getRadius() {
        return radius;
    }
}

public class AreaCalculator {
    public static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 4);
        Shape circle = new Circle(3);

        Rectangle r = (Rectangle) rectangle;
        Circle c = (Circle) circle;

        System.out.printf("%s (%.0f × %.0f): %.2f%n",
                rectangle.getName(), r.getLength(), r.getWidth(),
                rectangle.calculateArea());

        System.out.printf("%s (radius %.0f): %.2f%n",
                circle.getName(), c.getRadius(), circle.calculateArea());
    }
}
