// Description: Demonstrates the MyRectangle class using MyPoint objects.
// Author: Brandon Maloney & SD14
// Date: 2025-10-07

public class TestMyRectangle {
    public static void main(String[] args) {
        // Create rectangles
        MyRectangle rect1 = new MyRectangle(new MyPoint(0, 0), new MyPoint(4, 5));
        MyRectangle rect2 = new MyRectangle(2, 3, 7, 8);

        // Print initial rectangles
        System.out.println(rect1);
        System.out.println("Width: " + rect1.getWidth());
        System.out.println("Height: " + rect1.getHeight());
        System.out.println("Area: " + rect1.getArea());
        System.out.println("Perimeter: " + rect1.getPerimeter());

        System.out.println();

        System.out.println(rect2);
        System.out.println("Width: " + rect2.getWidth());
        System.out.println("Height: " + rect2.getHeight());
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Perimeter: " + rect2.getPerimeter());

        // Modify rectangle
        rect2.setTopLeft(new MyPoint(1, 1));
        rect2.setBottomRight(new MyPoint(6, 6));
        System.out.println();
        System.out.println("After modifying rect2:");
        System.out.println(rect2);
        System.out.println("Width: " + rect2.getWidth());
        System.out.println("Height: " + rect2.getHeight());
        System.out.println("Area: " + rect2.getArea());
        System.out.println("Perimeter: " + rect2.getPerimeter());
    }
}
