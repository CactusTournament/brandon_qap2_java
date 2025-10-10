# Campus Demo

A Java project modeling a university campus using object-oriented principles. Demonstrates **aggregation** and **composition** by combining buildings, fountains, and walkways into a cohesive `CampusMap`.

---

## Application Purpose

Simulates a campus layout, allowing users to:

- **Add buildings** (rectangles) and **fountains** (circles) to the campus map
- **Create walkways** connecting buildings and fountains
- **Calculate** total walkway lengths and fountain areas
- **Verify connectivity** between buildings

Reinforces concepts such as object aggregation, composition, and method overloading.

---

## Class Overview

| Class                | Description                                                                                  |
|----------------------|----------------------------------------------------------------------------------------------|
| `MyPoint.java`       | 2D point with `x` and `y` coordinates                                                        |
| `MyLine.java`        | Line between two `MyPoint` objects; calculates length and gradient                           |
| `MyRectangle.java`   | Rectangle with top-left and bottom-right corners; includes `getCenter()` method              |
| `MyCircle.java`      | Circle with center point and radius; includes area calculation method                        |
| `CampusMap.java`     | Aggregates buildings, walkways, and fountains; provides methods for adding and calculating   |
| `TestCampusMap.java` | Driver class to demonstrate all `CampusMap` functionality                                    |

---

## How to Compile & Run

All source files are in the `CampusDemo` folder.

1. **Open a terminal** in the parent directory of `CampusDemo`.
2. **Compile all Java files:**
    ```bash
    javac CampusDemo/*.java
    ```
3. **Run the test driver:**
    ```bash
    java CampusDemo.TestCampusMap
    ```

---

## Example Output

```
Added building: MyRectangle[topLeft=(100,100),bottomRight=(300,300)]
Added building: MyRectangle[topLeft=(600,150),bottomRight=(850,400)]
Added building: MyRectangle[topLeft=(400,600),bottomRight=(450,650)]
Added building: MyRectangle[topLeft=(480,600),bottomRight=(530,650)]
Added building: MyRectangle[topLeft=(560,600),bottomRight=(610,650)]
Added building: MyRectangle[topLeft=(640,600),bottomRight=(690,650)]
Added building: MyRectangle[topLeft=(720,600),bottomRight=(770,650)]
Added fountain: MyCircle[center=(500,400), radius=50.0]
Added walkway: MyLine[begin=(200,200),end=(725,275)]
Added walkway: MyLine[begin=(200,200),end=(500,400)]
Added walkway: MyLine[begin=(725,275),end=(500,400)]
Added walkway: MyLine[begin=(425,625),end=(500,400)]
Added walkway: MyLine[begin=(745,625),end=(500,400)]

===== Campus Summary =====
Buildings: 7
Walkways: 5
Fountains: 1
Total Walkway Length: 1718.09 m
Total Fountain Area: 7853.98 m^2
===========================

Checking walkway between Science Hall and Library: true
Checking walkway between LectureRoom1 and Library: false
```

---

## Notes

- Walkways can connect buildings to buildings or buildings to fountains.
- Ensure all dependencies (`MyPoint`, `MyLine`, `MyRectangle`, `MyCircle`) are in the `CampusDemo` package and folder.
- Project can be run from the command line or using VSCode.

---

## Authors

Created by **Brandon Maloney & SD14**
