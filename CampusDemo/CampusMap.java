// Description: Aggregates buildings, fountains, and walkways to model a campus layout.
// Author: Brandon Maloney & SD14
// Date: 2025-10-08

package CampusDemo;

import java.util.ArrayList;

public class CampusMap {
    private ArrayList<MyRectangle> buildings;
    private ArrayList<MyLine> walkways;
    private ArrayList<MyCircle> fountains;

    // Constructor
    public CampusMap() {
        buildings = new ArrayList<>();
        walkways = new ArrayList<>();
        fountains = new ArrayList<>();
    }

    // Adds a building to the campus
    public void addBuilding(MyRectangle building) {
        buildings.add(building);
        System.out.println("Added building: " + building);
    }

    // Adds a fountain to the campus
    public void addFountain(MyCircle fountain) {
        fountains.add(fountain);
        System.out.println("Added fountain: " + fountain);
    }

    // Adds a walkway between two buildings (rectangles) using their centers
    public void addWalkway(MyRectangle from, MyRectangle to) {
        if (!buildings.contains(from) || !buildings.contains(to)) {
            System.out.println("Error: One or both buildings are not on the campus map.");
            return;
        }

        MyPoint fromCenter = from.getCenter();
        MyPoint toCenter = to.getCenter();
        MyLine walkway = new MyLine(fromCenter, toCenter);
        walkways.add(walkway);
        System.out.println("Added walkway: " + walkway);
    }

    // Adds a walkway from a building to a fountain (circle)
    public void addWalkway(MyRectangle from, MyCircle to) {
        if (!buildings.contains(from)) {
            System.out.println("Error: Building is not on the campus map.");
            return;
        }
        if (!fountains.contains(to)) {
            System.out.println("Error: Fountain is not on the campus map.");
            return;
        }

        MyPoint fromCenter = from.getCenter();
        MyPoint toCenter = to.getCenter();
        MyLine walkway = new MyLine(fromCenter, toCenter);
        walkways.add(walkway);
        System.out.println("Added walkway: " + walkway);
    }

    // Calculates the total length of all walkways
    public double calculateTotalWalkwayLength() {
        double total = 0.0;
        for (MyLine line : walkways) {
            total += line.getLength();
        }
        return total;
    }

    // Calculates the total area of all fountains
    public double calculateTotalFountainArea() {
        double total = 0.0;
        for (MyCircle fountain : fountains) {
            total += fountain.getArea();
        }
        return total;
    }

    // Checks if a walkway exists between two buildings
    public boolean isWalkwayFromTo(MyRectangle from, MyRectangle to) {
        MyPoint fromCenter = from.getCenter();
        MyPoint toCenter = to.getCenter();

        for (MyLine line : walkways) {
            MyPoint a = line.getBegin();
            MyPoint b = line.getEnd();
            boolean connects = (a.getX() == fromCenter.getX() && a.getY() == fromCenter.getY()
                    && b.getX() == toCenter.getX() && b.getY() == toCenter.getY())
                    || (a.getX() == toCenter.getX() && a.getY() == toCenter.getY()
                    && b.getX() == fromCenter.getX() && b.getY() == fromCenter.getY());
            if (connects) {
                return true;
            }
        }
        return false;
    }

    // Prints a summary of the campus map
    public void printSummary() {
        System.out.println("\n===== Campus Summary =====");
        System.out.println("Buildings: " + buildings.size());
        System.out.println("Walkways: " + walkways.size());
        System.out.println("Fountains: " + fountains.size());
        System.out.printf("Total Walkway Length: %.2f m%n", calculateTotalWalkwayLength());
        System.out.printf("Total Fountain Area: %.2f m^2%n", calculateTotalFountainArea());
        System.out.println("===========================");
    }
}
