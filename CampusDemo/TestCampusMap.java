// Description: Demonstrates the CampusMap class and its aggregation of shapes.
// Author: Brandon Maloney & SD14
// Date: 2025-10-08

package CampusDemo;

public class TestCampusMap {
    public static void main(String[] args) {
        CampusMap map = new CampusMap();

        // Create Buildings
        MyRectangle scienceHall = new MyRectangle(new MyPoint(100, 100), new MyPoint(300, 300));
        MyRectangle library = new MyRectangle(new MyPoint(600, 150), new MyPoint(850, 400));
        MyRectangle lectureRoom1 = new MyRectangle(new MyPoint(400, 600), new MyPoint(450, 650));
        MyRectangle lectureRoom2 = new MyRectangle(new MyPoint(480, 600), new MyPoint(530, 650));
        MyRectangle lectureRoom3 = new MyRectangle(new MyPoint(560, 600), new MyPoint(610, 650));
        MyRectangle lectureRoom4 = new MyRectangle(new MyPoint(640, 600), new MyPoint(690, 650));
        MyRectangle lectureRoom5 = new MyRectangle(new MyPoint(720, 600), new MyPoint(770, 650));

        // Add Buildings
        map.addBuilding(scienceHall);
        map.addBuilding(library);
        map.addBuilding(lectureRoom1);
        map.addBuilding(lectureRoom2);
        map.addBuilding(lectureRoom3);
        map.addBuilding(lectureRoom4);
        map.addBuilding(lectureRoom5);

        // Add Fountain
        MyCircle fountain = new MyCircle(new MyPoint(500, 400), 50);
        map.addFountain(fountain);

        // Add Walkways
        map.addWalkway(scienceHall, library);
        map.addWalkway(scienceHall, fountain);
        map.addWalkway(library, fountain);
        map.addWalkway(lectureRoom1, fountain);
        map.addWalkway(lectureRoom5, fountain);

        // Display Summary
        map.printSummary();

        // Check Walkway Existence
        System.out.println("\nChecking walkway between Science Hall and Library: " +
                map.isWalkwayFromTo(scienceHall, library));
        System.out.println("Checking walkway between LectureRoom1 and Library: " +
                map.isWalkwayFromTo(lectureRoom1, library));
    }
}
