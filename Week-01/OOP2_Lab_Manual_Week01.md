# Object Oriented Programming II Lab
### Lab Manual — Week 01: Java Fundamentals

| | |
|---|---|
| **Course Code** | CSE 0613-2202 |
| **Course Title** | Object Oriented Programming II Lab |
| **Course Instructor** | Md. Hasibur Rahman, Lecturer, Dept. of CSE, Khwaja Yunus Ali University |
| **Week** | 01 |

---

## Objectives

By the end of this lab, students will be able to:
- Write, compile, and run a basic Java program.
- Use correct Java syntax, comments, and output statements.
- Declare variables of different data types and apply type casting.
- Use Java operators, strings, and the `Math` class.
- Apply conditional statements (`if...else`, `switch`) and loops (`while`, `for`).
- Use `break` and `continue` to control loop execution.
- Declare, initialize, and traverse Java arrays.

---

## 1. Java Syntax

Every Java program is organized around **classes**. A class name must match its file name, and execution always starts from the `main` method — `public static void main(String[] args)`. Java is case-sensitive, and every statement ends with a semicolon `;`.

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, Java!");
    }
}
```

**Key points:**
- File name: `Main.java` (must match the public class name).
- `public class Main` → class declaration.
- `main` → entry point of the program.
- `System.out.println()` → prints output followed by a new line.

---

## 2. Java Output

Java provides several ways to print output to the console.

```java
public class OutputDemo {
    public static void main(String[] args) {
        System.out.println("This prints with a new line at the end.");
        System.out.print("This prints ");
        System.out.print("without a new line.");
        System.out.println();
        System.out.printf("Formatted number: %d, Text: %s%n", 25, "Java");
    }
}
```

- `println()` — prints and moves to the next line.
- `print()` — prints without moving to the next line.
- `printf()` — prints formatted output using format specifiers (`%d`, `%s`, `%f`, etc.).

---

## 3. Java Comments

Comments are ignored by the compiler and used to explain code.

```java
public class CommentDemo {
    public static void main(String[] args) {
        // This is a single-line comment
        System.out.println("Comments do not affect execution.");

        /* This is a
           multi-line comment */
        System.out.println("Still runs normally.");

        /**
         * Javadoc comment — used to document classes and methods
         * @author Student
         */
    }
}
```

---

## 4. Java Variables

A variable is a named container for storing data. Java is **statically typed**, so a variable's type must be declared.

```java
public class VariableDemo {
    public static void main(String[] args) {
        int age = 21;
        double price = 99.99;
        char grade = 'A';
        String name = "Rahim";

        System.out.println("Name: " + name);
        System.out.println("Age: " + age);
        System.out.println("Price: " + price);
        System.out.println("Grade: " + grade);
    }
}
```

**Naming rules:** must start with a letter, `$`, or `_`; cannot start with a digit; case-sensitive; cannot use reserved keywords.

---

## 5. Java Data Types

Java has **primitive** types (byte, short, int, long, float, double, char, boolean) and **non-primitive/reference** types (String, Array, Class, etc.).

```java
public class DataTypeDemo {
    public static void main(String[] args) {
        byte b = 10;
        short s = 1000;
        int i = 100000;
        long l = 15000000000L;
        float f = 5.75f;
        double d = 19.99;
        char c = 'J';
        boolean flag = true;

        System.out.println(b + " " + s + " " + i + " " + l);
        System.out.println(f + " " + d + " " + c + " " + flag);
    }
}
```

| Type | Size | Example |
|---|---|---|
| byte | 1 byte | 127 |
| short | 2 bytes | 32000 |
| int | 4 bytes | 100000 |
| long | 8 bytes | 15000000000L |
| float | 4 bytes | 5.75f |
| double | 8 bytes | 19.99 |
| char | 2 bytes | 'A' |
| boolean | 1 bit | true/false |

---

## 6. Java Type Casting

Type casting converts one data type into another.

```java
public class TypeCastingDemo {
    public static void main(String[] args) {
        // Widening (automatic) casting: smaller -> larger type
        int myInt = 9;
        double myDouble = myInt;
        System.out.println("Widening: " + myInt + " -> " + myDouble);

        // Narrowing (manual) casting: larger -> smaller type
        double anotherDouble = 9.78;
        int anotherInt = (int) anotherDouble;
        System.out.println("Narrowing: " + anotherDouble + " -> " + anotherInt);
    }
}
```

---

## 7. Java Operators

Java supports arithmetic, assignment, comparison, logical, and unary operators.

```java
public class OperatorDemo {
    public static void main(String[] args) {
        int a = 10, b = 3;

        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b = " + (a / b));
        System.out.println("a % b = " + (a % b));

        System.out.println("a > b: " + (a > b));
        System.out.println("a == b: " + (a == b));
        System.out.println("a > 5 && b < 5: " + (a > 5 && b < 5));
        System.out.println("a > 5 || b > 5: " + (a > 5 || b > 5));
    }
}
```

---

## 8. Java Strings

`String` is a reference type used to store text, with many built-in methods.

```java
public class StringDemo {
    public static void main(String[] args) {
        String greeting = "Hello, World!";

        System.out.println("Length: " + greeting.length());
        System.out.println("Uppercase: " + greeting.toUpperCase());
        System.out.println("Lowercase: " + greeting.toLowerCase());
        System.out.println("Substring: " + greeting.substring(7));
        System.out.println("Contains 'World': " + greeting.contains("World"));
        System.out.println("Replaced: " + greeting.replace("World", "Java"));

        String first = "Java";
        String second = "Programming";
        System.out.println("Concatenated: " + first + " " + second);
    }
}
```

---

## 9. Java Math

The `Math` class provides methods for mathematical operations.

```java
public class MathDemo {
    public static void main(String[] args) {
        System.out.println("Max: " + Math.max(10, 20));
        System.out.println("Min: " + Math.min(10, 20));
        System.out.println("Sqrt: " + Math.sqrt(64));
        System.out.println("Power: " + Math.pow(2, 5));
        System.out.println("Absolute: " + Math.abs(-15));
        System.out.println("Random (0-1): " + Math.random());
        System.out.println("Round: " + Math.round(4.6));
    }
}
```

---

## 10. Java Booleans

A `boolean` holds only `true` or `false`, commonly the result of comparisons.

```java
public class BooleanDemo {
    public static void main(String[] args) {
        boolean isJavaFun = true;
        boolean isFishTasty = false;

        System.out.println(isJavaFun);
        System.out.println(isFishTasty);

        int x = 10;
        int y = 9;
        System.out.println(x > y); // true
        System.out.println(x == y); // false
    }
}
```

---

## 11. Java If...Else

Used for conditional execution of code blocks.

```java
public class IfElseDemo {
    public static void main(String[] args) {
        int marks = 75;

        if (marks >= 80) {
            System.out.println("Grade: A+");
        } else if (marks >= 60) {
            System.out.println("Grade: A");
        } else if (marks >= 40) {
            System.out.println("Grade: B");
        } else {
            System.out.println("Grade: F");
        }

        // Ternary operator (short form of if-else)
        int a = 5, b = 10;
        int max = (a > b) ? a : b;
        System.out.println("Max value: " + max);
    }
}
```

---

## 12. Java Switch

An alternative to multiple `if...else` statements for checking a single variable against many values.

```java
public class SwitchDemo {
    public static void main(String[] args) {
        int day = 3;
        String dayName;

        switch (day) {
            case 1:
                dayName = "Sunday";
                break;
            case 2:
                dayName = "Monday";
                break;
            case 3:
                dayName = "Tuesday";
                break;
            case 4:
                dayName = "Wednesday";
                break;
            default:
                dayName = "Invalid day";
        }
        System.out.println("Day: " + dayName);
    }
}
```

---

## 13. Java While Loop

Repeats a block of code as long as a condition is true.

```java
public class WhileLoopDemo {
    public static void main(String[] args) {
        int i = 1;
        while (i <= 5) {
            System.out.println("Count: " + i);
            i++;
        }

        // do-while: executes at least once
        int j = 1;
        do {
            System.out.println("Do-While Count: " + j);
            j++;
        } while (j <= 5);
    }
}
```

---

## 14. Java For Loop

Used when the number of iterations is known in advance.

```java
public class ForLoopDemo {
    public static void main(String[] args) {
        for (int i = 1; i <= 5; i++) {
            System.out.println("Iteration: " + i);
        }

        // For-each loop (used with arrays/collections)
        int[] numbers = {10, 20, 30};
        for (int num : numbers) {
            System.out.println("Number: " + num);
        }
    }
}
```

---

## 15. Java Break/Continue

`break` exits a loop immediately; `continue` skips the current iteration and moves to the next one.

```java
public class BreakContinueDemo {
    public static void main(String[] args) {
        System.out.println("Break example:");
        for (int i = 1; i <= 10; i++) {
            if (i == 5) {
                break;
            }
            System.out.println(i);
        }

        System.out.println("Continue example:");
        for (int i = 1; i <= 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.println(i);
        }
    }
}
```

---

## 16. Java Arrays

An array stores multiple values of the same type in a single variable.

```java
public class ArrayDemo {
    public static void main(String[] args) {
        int[] marks = {90, 85, 78, 92, 60};

        System.out.println("First element: " + marks[0]);
        System.out.println("Array length: " + marks.length);

        // Traversing with for loop
        for (int i = 0; i < marks.length; i++) {
            System.out.println("marks[" + i + "] = " + marks[i]);
        }

        // Traversing with for-each loop
        int sum = 0;
        for (int m : marks) {
            sum += m;
        }
        System.out.println("Sum: " + sum);
        System.out.println("Average: " + (double) sum / marks.length);

        // 2D array
        int[][] matrix = { {1, 2, 3}, {4, 5, 6} };
        for (int[] row : matrix) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }
}
```

---

## Class Exercises

Complete the following in the lab. Compile and run each program, and show the output to your instructor.

1. Write a program that declares an `int`, a `double`, a `char`, and a `boolean` variable, and prints all of them using `println()` and string concatenation.
2. Write a program that takes two `double` values and prints their sum, difference, product, quotient, and remainder using arithmetic operators.
3. Write a program that stores your full name in a `String` variable and prints: its length, the uppercase version, and the first 3 characters (using `substring`).
4. Write a program using the `Math` class to find the square root, power (value raised to 3), and absolute value of a negative number entered by you.
5. Write a program that checks whether a given number is positive, negative, or zero using `if...else`.
6. Write a program using `switch` that takes a month number (1–12) and prints the number of days in that month.
7. Write a program using a `while` loop to print the multiplication table of a number from 1 to 10.
8. Write a program using a `for` loop to print all even numbers between 1 and 50.
9. Write a program that prints numbers from 1 to 20 but skips multiples of 3 (use `continue`) and stops completely if the number exceeds 15 (use `break`).
10. Write a program that declares an integer array of 6 elements, finds the largest and smallest values, and prints the array in reverse order.

---

## Home Tasks

Submit the following as a single `.java` (or PDF of code + output) file before the next lab session.

1. **Type Casting Practice:** Write a program that takes a `double` value representing a student's CGPA and casts it to an `int`. Explain in a comment why the decimal part is lost.
2. **Grading System:** Using nested `if...else`, write a program that takes marks (0–100) as input and prints the grade according to the following scale: A+ (80–100), A (70–79), A- (60–69), B (50–59), C (40–49), F (below 40).
3. **Simple Calculator with Switch:** Write a program that takes two numbers and an operator symbol (`+`, `-`, `*`, `/`) as input, and uses `switch` to perform the correct calculation.
4. **Loop Comparison:** Write the same program (print all odd numbers from 1 to 100) three times — once with a `for` loop, once with a `while` loop, and once with a `do-while` loop. Compare the outputs.
5. **Array Statistics:** Write a program that declares an array of 10 integers (values of your choice), then calculates and prints: the sum, average, maximum, minimum, and how many elements are above the average.
6. **String and Array Challenge:** Declare a `String` array of 5 fruit names. Using a loop, print each fruit name in uppercase along with its length (`.length()`).

> **Note:** For every home task, include the source code, a screenshot (or copy) of the program output, and a one-line comment explaining what the program does.

---
*Prepared for CSE 0613-2202 — Object Oriented Programming II Lab, Dept. of CSE, Khwaja Yunus Ali University.*
