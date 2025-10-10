# LineDemo Project

A Java project demonstrating object-oriented programming concepts with classes for points and lines. Calculate distances, gradients, and manipulate points in 2D space.

---

## Purpose

Practice composition and class design in Java.  
- **MyLine**: Composed of two **MyPoint** objects  
- Demonstrates calculation of line properties (length, gradient)  
- Provides string representations for easy debugging

---

## Classes

| File            | Description                                      |
|-----------------|--------------------------------------------------|
| `MyPoint.java`  | 2D point with `x` and `y` coordinates            |
| `MyLine.java`   | Line defined by a begin and end `MyPoint`        |
| `TestMyLine.java` | Demo for `MyLine` and `MyPoint` functionality  |

---

## How to Compile & Run

### Option 1: Default Package

```sh
cd path/to/LineDemo
javac *.java
java TestMyLine
```

### Option 2: Using a Package

Add `package LineDemo;` to all `.java` files.

```sh
cd path/to/parent-folder
javac LineDemo/*.java
java LineDemo.TestMyLine
```

---

## Running in VS Code

1. Open the `LineDemo` folder in VS Code
2. Install the **Java Extension Pack**
3. Open `TestMyLine.java`
4. Click the Run button (▶️) or press **F5**
5. View output in the Terminal/Output pane

---

## Notes

- If using packages, ensure folder structure matches the package name
- VS Code compiles automatically; manual `javac` is optional

---

## Example Output

```
MyLine[begin=(0,0),end=(3,4)]
Length: 5.0
Gradient: 0.9272952180016122

MyLine[begin=(1,2),end=(4,6)]
Length: 5.0
Gradient: 0.9272952180016122

After modifying line2:
MyLine[begin=(0,0),end=(0,5)]
Length: 5.0
Gradient: 1.5707963267948966
```

---

##  Implementation Notes

- `MyLine` uses composition (holds two `MyPoint` objects)
- `getLength()`: Calculates distance between points
- `getGradient()`: Calculates slope with `Math.atan2(yDiff, xDiff)`
- `toString()`: Human-readable line representation

---

## Authors

Created by **Brandon Maloney & SD14**
