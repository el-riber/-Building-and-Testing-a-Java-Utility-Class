

# MathUtils – Java Utility Class

This project includes a simple Java utility class called **MathUtils** that provides basic mathematical operations using static methods. It also includes a test class that demonstrates and verifies the functionality of each method, including edge cases.

---

## 📌 Features

The `MathUtils` class contains the following static methods:

| Method | Description |
|--------|-----------------------------|
| `add(int a, int b)` | Returns the sum of two integers |
| `subtract(int a, int b)` | Returns the result of subtracting `b` from `a` |
| `multiply(int a, int b)` | Returns the product of two integers |
| `divide(int a, int b)` | Returns the quotient as a `double` and returns `Double.NaN` if dividing by zero |

---

## 🧪 Testing

The project includes a `TestMathUtils` class with a `main` method to test all functions.  
The tests include **normal** and **edge** cases.

### ✅ Normal Test Cases
- `add(5, 7)` → 12  
- `subtract(10, 3)` → 7  
- `multiply(4, 6)` → 24  
- `divide(20, 5)` → 4.0  

### ⚠️ Edge Test Cases
- `divide(5, 0)` → NaN  
- `add(-2, 2)` → 0  
- `multiply(0, 12345)` → 0  
- `divide(-7, 2)` → -3.5  

---

## ▶️ How to Run the Program

1. Open a terminal in the project folder.
2. Compile both Java files:

```bash
javac MathUtils.java TestMathUtils.java
````

3. Run the test program:

```bash
java TestMathUtils
```



