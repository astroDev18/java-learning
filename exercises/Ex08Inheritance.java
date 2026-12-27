import java.util.ArrayList;
import java.util.List;

/*
 * Exercise 08: Interfaces, inheritance and polymorphism
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Write your tests in main (hints are there), then run:  java -ea exercises/Ex08Inheritance.java
 *
 * Topics: interfaces, default methods, extends, super(...), abstract classes, @Override
 */
public class Ex08Inheritance {

    interface Shape {
        double area();

        double perimeter();

        /** A default method: every Shape gets this for free. Already done. */
        default String describe() {
            return String.format("%s with area %.2f", getClass().getSimpleName(), area());
        }
    }

    static class Circle implements Shape {
        private final double radius;

        Circle(double radius) {
            this.radius = radius;
        }

        @Override
        public double area() {
            return Math.PI * radius * radius;
        }
    
        @Override
        public double perimeter() {
            return 2*Math.PI*radius;
        }
    }

    static class Rectangle implements Shape {
        protected final double width;
        protected final double height;

        Rectangle(double width, double height) {
            this.width = width;
            this.height = height;
        }

        @Override
        public double area() {
            return width*height;
        }

        @Override
        public double perimeter() {
            return (width * 2) + (height * 2);
        }
    }

    /** A Square IS a Rectangle whose sides are equal. It inherits area() and perimeter(). */
    static class Square extends Rectangle {
        Square(double side) {
            super(side,side); // TODO: pass the right values to Rectangle's constructor
        }
    }

    /** Add up the areas. Polymorphism: call area() and each shape runs its own version. */
    static double totalArea(List<Shape> shapes) {
        double total = 0;
        
        for (Shape s : shapes) {    
            total += s.area();
        }
        return total;
    }

    /** The shape with the largest perimeter. You can assume the list isn't empty. */
    static Shape largestPerimeter(List<Shape> shapes) {
        Shape biggest = shapes.get(0);

        for (Shape s : shapes) {
            if (s.perimeter() > biggest.perimeter()) {
                biggest = s;
            };
        }
        return biggest;
    }

    /** An abstract class can't be created directly. Subclasses must implement sound(). */
    abstract static class Animal {
        private final String name;

        Animal(String name) {
            this.name = name;
        }

        String name() {
            return name;
        }

        abstract String sound();

        /** e.g. "Rex says Woof" */
        String speak() {
           return name() + " says " + sound(); 
        }
    }

    static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }

        @Override
        String sound() {
            return "Woof";
        }
    }

    static class Cat extends Animal {
        Cat(String name) {
            super(name);
        }

        @Override
        String sound() {
             return "Meow";
        }
    }

    public static void main(String[] args) {
        // Asserts are OFF unless you run with -ea. This stops you thinking tests passed when none ran.
        boolean on = false;
        assert on = true;
        if (!on) throw new IllegalStateException("Asserts are off. Run: java -ea exercises/Ex08Inheritance.java");

        // Write your own tests here with Java's built-in assert:
        //   assert add(2, 3) == 5 : "2 + 3";                       int, long, char, boolean
        //   assert name(1).equals("Ann") : name(1);                text, lists, maps, objects (not ==)
        //   assert Math.abs(half(3) - 1.5) < 0.001 : half(3);      doubles
        //   assert Arrays.equals(new int[] {1, 2}, firstTwo(a));   arrays (deepEquals for 2D)
        //   try { parse("x"); assert false : "should have thrown"; }
        //   catch (IllegalArgumentException e) { }                 exceptions
        // Work out the expected answer yourself from the method's comment, not by running your code.
        // Delete each "TEST" hint once you've covered it.
        // Each "DATA" line shows normal input -> output, and how many tests you owe that method.
        // Put the tests under it. The sample is only the easy case. The edge cases are yours to find.

        // DATA Circle.area [1 test]: new Circle(1.0).area() -> about 3.1416
        double test = new Circle(1.0).area();
        assert Math.abs(test-Math.PI) < 0.001 : "Expected 3.1416, got " + test;
        // DATA Circle.perimeter [1 test]: new Circle(1.0).perimeter() -> about 6.2832
        double test1 = new Circle(1.0).perimeter();
        assert Math.abs(test1-6.2832) < 0.001 : "Expected, got " + test1;
        // TEST Circle: area and perimeter. Choose a radius where the two answers differ (for radius 2 they're equal!).
        
        // DATA Rectangle.area [1 test]: new Rectangle(2.0, 3.0).area() -> 6.0
        double test2 = new Rectangle(2.0, 3.0).area();
        assert Math.abs(test2-6.0) < 0.001 : "Expected 6.0, got " + test2;
        // DATA Rectangle.perimeter [1 test]: new Rectangle(2.0, 3.0).perimeter() -> 10.0
        double test3 = new Rectangle(2.0, 3.0).perimeter();
        assert Math.abs(test3-10.0) < 0.001 : "Expected 10.0, got " + test3;
        // TEST Rectangle: area and perimeter with width and height different. Why different?
        
        double test4 = new Rectangle(1.0, 2.0).area();
        assert Math.abs(test4-2.0) < 0.001 : "Expected 2.0, got " + test4;
        

        // DATA Square.area [1 test]: new Square(3.0).area() -> 9.0
        // DATA Square.perimeter [1 test]: new Square(3.0).perimeter() -> 12.0
        // TEST Square: area and perimeter. This tests what you pass to super(...).
        double test5 = new Square(3.0).area();
        assert Math.abs(test5-9.0) < 0.001 : "Expected 9.0, got " + test5;
        
        double test6 = new Square(3.0).perimeter();
        assert Math.abs(test6-12.0) < 0.001 : "Expected 12.0, got " + test6;


        // DATA describe [1 test]: new Rectangle(2.0, 3.0).describe() -> "Rectangle with area 6.00"
        String test7 = new Rectangle(2.0,3.0).describe();
        assert test7.equals("Rectangle with area 6.00") : "Expected Rectangle with area 6.00, got " + test7;

        // TEST describe: the text for one shape. It uses getClass().getSimpleName(), so what name should appear?
        // DATA totalArea [2 tests]: List.of(new Square(1.0), new Square(2.0)) -> 5.0
        List<Shape> results = List.of(new Square(1.0), new Square(2.0));
        
        // TEST totalArea: a List<Shape> with different kinds of shape in it.
        // TEST totalArea: an empty list.
        double test8 = totalArea(results);
        assert Math.abs(test8-5.0) < 0.001 : "Expected 5.0, got " + test8;
        // DATA largestPerimeter [1 test]: a List<Shape> -> one Shape from that list
        // TEST largestPerimeter: put the winner somewhere other than first. Checking getClass().getSimpleName() is an easy way to compare.
        
        List<Shape> shapes2 = List.of(new Square(1.0),new Rectangle(2.0, 5.0));
        Shape test9 = largestPerimeter(shapes2);

        assert Math.abs(test9.perimeter() - 14.0) < 0.001;
        // DATA speak [3 tests]: new Dog("Rex").speak() -> "Rex says Woof", and a Cat says Meow
        
        // TEST Dog and Cat: what speak() returns for each.
         String test10 = new Dog("Rex").speak(); 
         assert test10.equals("Rex says Woof") : "Expected Rex says Woof, got " + test10;
        // TEST Animal: store a Cat in a variable of type Animal. Whose sound() runs?
        String test11 = new Cat("Ferret").speak();
        assert test11.equals("Ferret says Meow");   
        System.out.println("Ex08Inheritance: no assert failed.");
    }
}
