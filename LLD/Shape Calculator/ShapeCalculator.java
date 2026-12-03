// Define an abstract Shape class that stores its name, declares area()
// and perimeter(), and implements describe() once for every shape.
//
// Implement Circle and Rectangle as concrete Shape subclasses.
// ShapeCalculator is provided. Do not modify it.
import java.util.*;
abstract class Shape{
    private String name;

    protected Shape(String name){
        this.name = name;
    }
    public abstract double area();
    public abstract double perimeter();
    public String describe(){
        return String.format("Shape: %s, Area: %.2f, Perimeter: %.2f", name, area(),perimeter());
    }

}


class Circle extends Shape{
    double radius;
    double pi = Math.PI;
Circle(double radius){
    super("Circle");
    this.radius = radius;
}
@Override
public double area(){
    return pi*radius*radius;
}
@Override
public double perimeter(){
    return 2*pi*radius;
}


}

class Rectangle extends Shape{
    double width;
    double height;
    Rectangle(double width,double height){
        super("Rectangle");
        this.width = width;
        this.height = height;
    }
@Override
    public double area(){
        return width*height;
    }
    @Override
    public double perimeter(){
        return 2*(width+height);
    }
    
}
class ShapeCalculator {
    private final List<Shape> shapes = new ArrayList<>();

    public ShapeCalculator() {
    }

    public int addCircle(double radius) {
        shapes.add(new Circle(radius));
        return shapes.size() - 1;
    }

    public int addRectangle(double width, double height) {
        shapes.add(new Rectangle(width, height));
        return shapes.size() - 1;
    }

    public double area(int index) {
        return shapes.get(index).area();
    }

    public double perimeter(int index) {
        return shapes.get(index).perimeter();
    }

    public String describe(int index) {
        return shapes.get(index).describe();
    }

    public double totalArea() {
        double sum = 0;
        for (Shape shape : shapes) {
            sum += shape.area();
        }
        return sum;
    }
    public static void main(String[] args) {
         ShapeCalculator obj = new ShapeCalculator();
  System.out.println(obj.addCircle(5));
  System.out.println(obj.addRectangle(4, 6));
   System.out.println(obj.describe(0));
    System.out.println(obj.describe(1));
 
  System.out.println(obj.totalArea());
    }
}


 