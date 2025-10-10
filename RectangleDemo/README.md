# RectangleDemo

A simple Java project demonstrating **object-oriented composition** with two classes: `MyPoint` and `MyRectangle`. The rectangle is defined by its **top-left** and **bottom-right** corners, both represented as `MyPoint` objects.

---

## Purpose

Model geometric relationships between points and rectangles, while practicing **encapsulation**, **composition**, and **class design** in Java.

---

## Features

- **Calculates:**  
    - Width & Height  
    - Area & Perimeter  
    - Textual representation of position & dimensions

---

## Files

| File                   | Description                                         |
|------------------------|-----------------------------------------------------|
| `MyPoint.java`         | Represents a point in 2D space (x, y coordinates).  |
| `MyRectangle.java`     | Represents a rectangle using two `MyPoint` objects. |
| `TestMyRectangle.java` | Demonstrates the functionality of `MyRectangle`.    |

---

## How to Compile and Run

```sh
#  1. Navigate to the folder
cd RectangleDemo

#  2. Compile
javac *.java

#  3. Run the demo
java TestMyRectangle
```

---

## Example Output

```
MyRectangle[topLeft=(0,0),bottomRight=(4,5)]
Width: 4
Height: 5
Area: 20
Perimeter: 18

MyRectangle[topLeft=(2,3),bottomRight=(7,8)]
Width: 5
Height: 5
Area: 25
Perimeter: 20

After modifying rect2:
MyRectangle[topLeft=(1,1),bottomRight=(6,6)]
Width: 5
Height: 5
Area: 25
Perimeter: 20
```

---

## Authors

Created by **Brandon Maloney & SD14**