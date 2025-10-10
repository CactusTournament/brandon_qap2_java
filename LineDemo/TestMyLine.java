// Description: Demonstrates the MyLine and MyPoint classes.
// Author: Brandon Maloney & SD14
// Date: 2025-10-06

public class TestMyLine {
    public static void main(String[] args) {
        // Create lines
        MyLine line1 = new MyLine(0, 0, 3, 4);
        MyLine line2 = new MyLine(new MyPoint(1, 2), new MyPoint(4, 6));

        // Print initial lines
        System.out.println(line1); // MyLine[begin=(0,0),end=(3,4)]
        System.out.println("Length: " + line1.getLength()); // 5.0
        System.out.println("Gradient: " + line1.getGradient());

        System.out.println();

        System.out.println(line2); // MyLine[begin=(1,2),end=(4,6)]
        System.out.println("Length: " + line2.getLength());
        System.out.println("Gradient: " + line2.getGradient());

        // Modify line2 points
        line2.setBeginXY(0, 0);
        line2.setEndXY(0, 5);

        System.out.println();
        System.out.println("After modifying line2:");
        System.out.println(line2); // MyLine[begin=(0,0),end=(0,5)]
        System.out.println("Length: " + line2.getLength()); // 5.0
        System.out.println("Gradient: " + line2.getGradient()); // Math.PI/2
    }
}
