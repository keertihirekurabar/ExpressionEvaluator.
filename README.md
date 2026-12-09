
# Expression Evaluator with Recovery

## 1. Project Details
- Course: Object Oriented Programming with Java
- Course Code: 1BCS302
- Project Type: Micro Project1
- Programming Language: Java

## 2. Problem Statement

Develop a Java-based Expression Evaluator that accepts arithmetic expressions, evaluates them, handles invalid inputs and recovers from errors without terminating the program.

## 3. Objectives

1. To evaluate basic arithmetic expressions.
2. To perform addition, subtraction, multiplication and division.
3. To handle invalid expressions and operators.
4. To prevent division by zero.
5. To continue execution after errors.

## 4. Features

- Addition (+)
- Subtraction (-)
- Multiplication (*)
- Division (/)
- Error handling
- Recovery after invalid input
- Exit option

## 5. Java Concepts Used

- Classes and Objects
- Methods
- Static methods
- Exception Handling
- try-catch-finally
- Scanner class
- switch statement
- Loops

## 6. Project Structure

ExpressionEvaluator/
- src/
  - Main.java
  - ExpressionEvaluator.java
- README.md
- .gitignore

## 7. How to Compile and Run

Open the terminal in the project folder and execute:

    javac src/*.java

    java -cp src Main

## 8. Sample Input

    10 + 20
    20 / 0
    8 * 5
    exit

## 9. Sample Output

    Result = 30.0
    Error: Division by zero is not allowed!
    Result = 40.0
    Calculator closed.

## 10. Conclusion

The Expression Evaluator with Recovery successfully performs basic arithmetic operations and handles invalid inputs using exception handling. The program continues running even after errors, making it reliable and user-friendly.

