import java.util.List;

/*
 * Exercise 08: Interfaces, inheritance and polymorphism
 *
 * Replace every `throw new UnsupportedOperationException("TODO");` with your own code.
 * Run the checks with  ./check 08  (or F5 in Neovim) until everything passes.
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
            throw new UnsupportedOperationException("TODO");
        }

        @Override
        public double perimeter() {
            throw new UnsupportedOperationException("TODO");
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
            throw new UnsupportedOperationException("TODO");
        }

        @Override
        public double perimeter() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    /** A Square IS a Rectangle whose sides are equal. It inherits area() and perimeter(). */
    static class Square extends Rectangle {
        Square(double side) {
            super(0, 0); // TODO: pass the right values to Rectangle's constructor
        }
    }

    /** Add up the areas. Polymorphism: call area() and each shape runs its own version. */
    static double totalArea(List<Shape> shapes) {
        throw new UnsupportedOperationException("TODO");
    }

    /** The shape with the largest perimeter. You can assume the list isn't empty. */
    static Shape largestPerimeter(List<Shape> shapes) {
        throw new UnsupportedOperationException("TODO");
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
            throw new UnsupportedOperationException("TODO");
        }
    }

    static class Dog extends Animal {
        Dog(String name) {
            super(name);
        }

        @Override
        String sound() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    static class Cat extends Animal {
        Cat(String name) {
            super(name);
        }

        @Override
        String sound() {
            throw new UnsupportedOperationException("TODO");
        }
    }

    public static void main(String[] args) {
        Check.close("Circle(1).area()", Math.PI, () -> new Circle(1).area());
        Check.close("Circle(2).perimeter()", 4 * Math.PI, () -> new Circle(2).perimeter());
        Check.close("Rectangle(3, 4).area()", 12, () -> new Rectangle(3, 4).area());
        Check.close("Rectangle(3, 4).perimeter()", 14, () -> new Rectangle(3, 4).perimeter());
        Check.close("Square(5).area()", 25, () -> new Square(5).area());
        Check.close("Square(5).perimeter()", 20, () -> new Square(5).perimeter());
        Check.eq("Rectangle(3, 4).describe()", "Rectangle with area 12.00", () -> new Rectangle(3, 4).describe());
        List<Shape> shapes = List.of(new Circle(1), new Rectangle(2, 3), new Square(4));
        Check.close("totalArea(circle, rectangle, square)", Math.PI + 6 + 16, () -> totalArea(shapes));
        Check.eq("largestPerimeter(...) is the Square", "Square",
                () -> largestPerimeter(shapes).getClass().getSimpleName());
        Check.eq("Dog(\"Rex\").speak()", "Rex says Woof", () -> new Dog("Rex").speak());
        Check.eq("Cat(\"Tom\").speak()", "Tom says Meow", () -> new Cat("Tom").speak());
        Check.eq("an Animal variable can hold a Cat", "Tom says Meow", () -> {
            Animal a = new Cat("Tom");
            return a.speak();
        });
        Check.done();
    }
}
