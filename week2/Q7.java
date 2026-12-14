package week2;

abstract class Shape {

    abstract double area();
}

class Circle extends Shape {

    double radius = 5;

    @Override
    double area() {
        return 3.14 * radius * radius;
    }
}

class Rectangle extends Shape {

    double length = 4;
    double width = 6;

    @Override
    double area() {
        return length * width;
    }
}

public class Q7 {

    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        System.out.println("Area of Circle: " + c.area());
        System.out.println("Area of Rectangle: " + r.area());
    }
}