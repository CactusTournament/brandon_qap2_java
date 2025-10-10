// Description: Represents a point in 2D space with x and y coordinates.
// Author: Brandon Maloney & SD14
// Date: 2025-10-07

package CampusDemo;

public class MyPoint {
    private int x;
    private int y;

    // Constructors
    public MyPoint() {
        this(0, 0);
    }

    public MyPoint(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Accessors and mutators
    public int getX() {
        return x;
    }

    public void setX(int x) {
        this.x = x;
    }

    public int getY() {
        return y;
    }

    public void setY(int y) {
        this.y = y;
    }

    public int[] getXY() {
        return new int[]{x, y};
    }

    public void setXY(int x, int y) {
        this.x = x;
        this.y = y;
    }

    // Distance to another point
    public double distance(MyPoint other) {
        int xDiff = this.x - other.x;
        int yDiff = this.y - other.y;
        return Math.sqrt(xDiff * xDiff + yDiff * yDiff);
    }

    @Override
    public String toString() {
        return "(" + x + "," + y + ")";
    }
}
