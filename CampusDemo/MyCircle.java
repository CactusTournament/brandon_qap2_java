// Description: Represents a circle using a center point and radius. Used for fountains on the campus map.
// Author: Brandon Maloney & SD14
// Date: 2025-10-08

package CampusDemo;

public class MyCircle {
    private MyPoint center;
    private double radius;

    public MyCircle(MyPoint center, double radius) {
        this.center = center;
        this.radius = radius;
    }

    public MyPoint getCenter() {
        return center;
    }

    public void setCenter(MyPoint center) {
        this.center = center;
    }

    public double getRadius() {
        return radius;
    }

    public void setRadius(double radius) {
        this.radius = radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public double getCircumference() {
        return 2 * Math.PI * radius;
    }

    public String toString() {
        return "MyCircle[center=" + center + ", radius=" + radius + "]";
    }
}
