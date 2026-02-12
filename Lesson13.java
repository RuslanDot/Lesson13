package homework;

import java.util.Scanner;

public class Lesson13 {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        System.out.println("Введіть радіус кола:");
        double radius = scanner.nextDouble();

        System.out.println("Введіть основу трикутника:");
        double base = scanner.nextDouble();

        System.out.println("Введіть висоту трикутника:");
        double height = scanner.nextDouble();

        System.out.println("Введіть сторону квадрата:");
        double side = scanner.nextDouble();

        Shape[] shapes = new Shape[] {
                new Circle(radius),
                new Triangle(base, height),
                new Square(side)
        };

        double totalArea = calculateTotalArea(shapes);
        System.out.println("Сумарна площа всіх фігур: " + totalArea);

        scanner.close();
    }

    public static double calculateTotalArea(Shape[] shapes) {
        double sum = 0;

        for (Shape shape : shapes) {
            sum += shape.getArea();
        }

        return sum;
    }
}


interface Shape {
    double getArea();
}


class Circle implements Shape {

    private double radius;

    public Circle(double radius) {
        this.radius = radius;
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;    // S = Пr²
    }
}


class Triangle implements Shape {

    private double base;
    private double height;

    public Triangle(double base, double height) {
        this.base = base;
        this.height = height;
    }

    @Override

    public double getArea() {
        return base * height / 2;   // S=1/2*a*h
    }
}


class Square implements Shape {

    private double side;

    public Square(double side) {
        this.side = side;
    }

    @Override
    public double getArea() {
        return side * side;     // S = a²
    }
}
