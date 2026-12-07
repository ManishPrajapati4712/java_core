# Java Core Learning Repository

## About This Project

This repository contains beginner-friendly Java programs written while learning **Java Core** concepts step by step. Each file focuses on a single concept or small exercise so it is easy to read, test, and understand.

## Purpose

This repository was created to practice and organize fundamental Java programming concepts in one place. A beginner can use these examples to:

- Understand Java syntax, variables, data types, arrays, strings, and regular expressions
- Learn decision-making with conditional statements
- Practice writing loops and simple number/pattern programs
- Learn Object-Oriented Programming (OOP) concepts including classes, inheritance, encapsulation, polymorphism, abstraction, interfaces, and packages

## Technologies Used

- **Java (JDK)** — Core Java language and standard compiler (`javac`) / runtime (`java`)
- **Visual Studio Code** (or any standard Java IDE) — Code editing and running individual programs

## Folder Structure

```text
java_core/
├── .gitignore
├── README.md
├── example.java
├── simple.java
├── Java_Abstraction/
│   ├── AbstractClass.java
│   ├── AbstractionExample.java
│   ├── AbstractVsInterface.java
│   ├── DefaultMethod.java
│   ├── InterfaceExample.java
│   ├── InterfaceVariable.java
│   ├── MultipleInheritance.java
│   ├── PrivateInterfaceMethod.java
│   └── StaticInterface.java
├── Java_Array/
│   └── Main.java
├── Java_Encapulation/
│   └── encapulation.java
├── Java_Regexp/
│   └── Main.java
├── Java_string/
│   └── Main.java
├── java_Encapsulation/
│   ├── BuiltInPackage.java
│   ├── Encapsulation.java
│   ├── Main.java
│   └── Student.java
├── java_Polymorphism/
│   ├── CovariantReturnType.java
│   ├── DynamicBinding.java
│   ├── FinalKeyword.java
│   ├── InstanceInitializerBlock.java
│   ├── InstanceofOperator.java
│   ├── MethodOverloading.java
│   ├── MethodOverriding.java
│   ├── RuntimePolymorphism.java
│   └── SuperKeyword.java
├── java_control/
│   ├── example1.java
│   ├── example2.java
│   └── example3.java
├── java_loop/
│   ├── example1.java
│   ├── example2.java
│   ├── example3.java
│   ├── example4.java
│   ├── example5.java
│   ├── example6.java
│   └── example7.java
└── java_oops/
    ├── example1.java
    ├── example2.java
    ├── example3.java
    ├── example4.java
    ├── example5.java
    ├── example6.java
    ├── example7.java
    ├── example8.java
    ├── example9.java
    ├── example10.java
    ├── example11.java
    ├── example12.java
    ├── example13.java
    ├── example14.java
    ├── example15.java
    ├── example16.java
    ├── example17.java
    ├── example18.java
    ├── example19.java
    ├── example20.java
    ├── example21.java
    ├── example22.java
    ├── example23.java
    ├── example24.java
    ├── example25.java
    ├── example26.java
    ├── example27.java
    ├── example28.java
    ├── example29.java
    ├── example30.java
    └── Main.java
```

## Complete File-by-File Explanation

| File Name | Folder | Java Topic | What This File Does |
|-----------|--------|------------|--------------------|
| `example.java` | Root (`java_core/`) | ASCII Character Shifting & Modulo Operator | Shifts the uppercase letter `'A'` backward by 2 positions with wrap-around using ASCII arithmetic and the modulo (`%`) operator, printing `'Y'`. |
| `simple.java` | Root (`java_core/`) | Variables, Scope & Naming Rules | Demonstrates variable declaration, initialization, re-assignment, local/instance/static variables, and valid vs. invalid variable naming rules. |
| `example1.java` | `java_control/` | `if-else` Statement | Checks whether a number (`10`) is even or odd using the remainder operator (`%`) and prints `"Even"` or `"Odd"`. |
| `example2.java` | `java_control/` | `if-else-if` Ladder | Checks whether a number (`-5`) is positive, negative, or zero and prints the matching result. |
| `example3.java` | `java_control/` | `if-else-if` Ladder | Compares two numbers (`10` and `20`) and prints which number is greater, or whether both are equal. |
| `example1.java` | `java_loop/` | `for` Loop | Counts backward from `10` down to `1` and prints each number on a new line. |
| `example2.java` | `java_loop/` | `for` Loop (Accumulator) | Uses a `for` loop to add the numbers from `1` to `10` and prints the total sum (`55`). |
| `example3.java` | `java_loop/` | `for` Loop & `break` Statement | Checks whether a number (`7`) is prime by testing divisors in a loop and stopping early with `break` if a divisor is found. |
| `example4.java` | `java_loop/` | `while` Loop | Counts how many digits are in a number (`12345`) by repeatedly dividing by `10` in a `while` loop. |
| `example5.java` | `java_loop/` | `while` Loop | Reverses the digits of a number (`1234` -> `4321`) using `% 10` and `/ 10` inside a `while` loop. |
| `example6.java` | `java_loop/` | Nested `for` Loops | Uses an outer loop and an inner loop to print a 5-row right-angled triangle star (`*`) pattern. |
| `example7.java` | `java_loop/` | `switch` Statement | Implements a simple calculator that performs `+`, `-`, `*`, or `/` on two numbers based on a `char` operator. |
| `example1.java` | `java_oops/` | Class and Object | Defines a `Student` class with fields (`name`, `age`, `marks`) and a `study()` method, creates an object, sets values, and prints them. |
| `example2.java` | `java_oops/` | Class and Multiple Objects | Creates two separate `Student` objects (`s1` and `s2`) with different data and displays each one using `display()`. |
| `example3.java` | `java_oops/` | Method Without Parameters | Shows how to define and call a simple method (`study()`) that takes no input parameters and returns nothing (`void`). |
| `example4.java` | `java_oops/` | Method With Parameters | Defines an `add(int a, int b)` method in `Calculator` that accepts two numbers as parameters and prints their sum. |
| `example5.java` | `java_oops/` | Method With Return Value | Defines an `add(int a, int b)` method that returns an `int` result to the caller using the `return` keyword. |
| `example6.java` | `java_oops/` | Method Overloading | Demonstrates multiple `add()` methods with the same name but different parameter counts (`2` vs. `3`) or types (`int` vs. `double`). |
| `example7.java` | `java_oops/` | Default Constructor | Creates a `Student` object without writing a constructor, showing Java's default values (`0` for `int`, `null` for `String`). |
| `example8.java` | `java_oops/` | No-Argument Constructor | Defines a `Student()` constructor with no parameters that assigns default values (`"Rahul"`, `20`) when an object is created. |
| `example9.java` | `java_oops/` | Parameterized Constructor | Defines a `Student(String n, int a)` constructor to initialize each new object with custom values at creation time. |
| `example10.java` | `java_oops/` | Constructor Overloading | Shows three constructors (`Student()`, `Student(String n)`, and `Student(String n, int a)`) in the same class for flexible object creation. |
| `example11.java` | `java_oops/` | Constructor Chaining (`this()`) | Calls the parameterized constructor from the no-argument constructor using `this("Unknown", 0)` to reuse initialization code. |
| `example12.java` | `java_oops/` | `static` Variable | Shows how an instance variable (`rollNo`) belongs to each object while a `static` variable (`college`) is shared across the class. |
| `example13.java` | `java_oops/` | `static` Method | Defines a `static` `add(int a, int b)` method in `Calculator` and calls it directly using the class name without creating an object. |
| `example14.java` | `java_oops/` | `static` Block | Demonstrates that a `static` block executes once when the class is first loaded, before any constructor runs. |
| `example15.java` | `java_oops/` | `this` Keyword (Variable Shadowing) | Uses `this.name` to distinguish the class instance variable from a constructor parameter with the same name. |
| `example16.java` | `java_oops/` | `this` Keyword (Method Call) | Demonstrates calling another method of the same class using `this.study()`. |
| `example17.java` | `java_oops/` | `this()` Constructor Call | Calls a parameterized constructor `Student(int age)` from the default constructor using `this(20)` and shows execution order. |
| `example18.java` | `java_oops/` | `this` Keyword (Pass Current Object) | Passes the current object (`this`) as an argument to another method (`show(Student s)`). |
| `example19.java` | `java_oops/` | `this` Keyword (Return Current Object) | Returns the current object from `getStudent()` using `return this`, allowing chained method calls like `s.getStudent().display()`. |
| `example20.java` | `java_oops/` | Single Inheritance | Demonstrates a `Dog` subclass inheriting `eat()` and `sleep()` methods from an `Animal` parent class using `extends`. |
| `example21.java` | `java_oops/` | Single Inheritance | A minimal single inheritance example where `Dog` inherits `eat()` from `Animal` and adds its own `bark()` method. |
| `example22.java` | `java_oops/` | Multilevel Inheritance | Demonstrates a three-level inheritance chain (`Grandfather` -> `Father` -> `Son`) where `Son` inherits methods from both ancestors. |
| `example23.java` | `java_oops/` | Hierarchical Inheritance | Shows two subclasses (`Dog` and `Cat`) both inheriting from the same parent class (`Animal`). |
| `example24.java` | `java_oops/` | `super` Keyword (Parent Variable) | Uses `super.number` inside `Child` to access the parent class's `number` variable when hidden by a child variable of the same name. |
| `example25.java` | `java_oops/` | `super` Keyword (Parent Method) | Uses `super.display()` inside `Child` to call the overridden `display()` method of `Parent`. |
| `example26.java` | `java_oops/` | `super()` Keyword (Parent Constructor) | Calls the `Parent()` constructor from `Child()` using `super()`, showing parent-before-child constructor execution. |
| `example27.java` | `java_oops/` | IS-A Relationship | Illustrates the IS-A relationship through inheritance (`Car extends Vehicle`, so a `Car` IS-A `Vehicle`). |
| `example28.java` | `java_oops/` | `instanceof` Operator | Uses `instanceof` to check at runtime whether a `Dog` object is an instance of `Dog` and `Animal`. |
| `example29.java` | `java_oops/` | Aggregation (HAS-A Relationship) | Models a `College` having a `Teacher` passed from outside, demonstrating weak HAS-A ownership (aggregation). |
| `example30.java` | `java_oops/` | Composition (Strong HAS-A Relationship) | Models a `House` creating and owning its own `Room` inside its constructor, demonstrating strong ownership (composition). |
| `Main.java` | `java_oops/` | Real-World OOP Mini Example | Combines `static` variable, aggregation (`Employee` has a `Department`), inheritance (`Manager extends Employee`), and `super(...)` in an Employee Management example. |
| `Main.java` | `Java_Array/` | Arrays (Max & Min) | Traverses an integer array (`{10, 25, 5, 40, 15}`) using a `for` loop to find and print the maximum and minimum values. |
| `Main.java` | `Java_string/` | Strings & Character Counting | Loops through `"Hello Java 123"` using `charAt()` and `Character.toLowerCase()` to count vowels, consonants, digits, and spaces. |
| `Main.java` | `Java_Regexp/` | Regular Expressions | Uses `String.matches()` with regex patterns to validate a password and an email address. |
| `encapulation.java` | `Java_Encapulation/` | Encapsulation & Validation | Defines a class with `private` fields (`id`, `name`, `marks`), a constructor, getters, a validated `setMarks()` method, and `displayDetails()`. |
| `BuiltInPackage.java` | `java_Encapsulation/` | Built-In Package (`Scanner`) | Imports `java.util.Scanner` to read a user's name from the console and print a greeting. |
| `Encapsulation.java` | `java_Encapsulation/` | Encapsulation (Getters & Setters) | Demonstrates hiding `Student` fields (`id`, `name`) as `private` and accessing them via `setId()`, `getId()`, `setName()`, and `getName()`. |
| `Student.java` | `java_Encapsulation/` | User-Defined Package Class | Defines a `public class Student` inside `package java_Encapsulation` with a `display()` method for use from another class. |
| `Main.java` | `java_Encapsulation/` | Importing User-Defined Package | Imports `java_Encapsulation.Student`, creates a `Student` object, and calls `display()`. |
| `MethodOverloading.java` | `java_Polymorphism/` | Compile-Time Polymorphism | Demonstrates method overloading in `Calculator` with multiple `add()` methods differing in parameter count and data type. |
| `MethodOverriding.java` | `java_Polymorphism/` | Method Overriding (`@Override`) | Demonstrates subclass `Dog` overriding the `sound()` method of parent class `Animal`. |
| `RuntimePolymorphism.java` | `java_Polymorphism/` | Runtime Polymorphism | Uses a parent `Animal` reference to hold `Dog` and `Cat` objects and invoke their overridden `sound()` methods at runtime. |
| `DynamicBinding.java` | `java_Polymorphism/` | Dynamic Binding | Shows runtime method dispatch where `Parent p = new Child()` calls the overridden `Child.show()` method. |
| `CovariantReturnType.java` | `java_Polymorphism/` | Covariant Return Type | Demonstrates overriding `Animal getAnimal()` in `Dog` with a more specific return type (`Dog`). |
| `SuperKeyword.java` | `java_Polymorphism/` | `super` Keyword | Shows `super()`, `super.name`, and `super.sound()` in `Dog` to access the parent `Animal` constructor, variable, and method. |
| `FinalKeyword.java` | `java_Polymorphism/` | `final` Keyword | Demonstrates `final class`, `final` variable, and `final` method to prevent inheritance, reassignment, and overriding. |
| `InstanceInitializerBlock.java` | `java_Polymorphism/` | Instance Initializer Block | Shows an instance initializer block `{ ... }` running before the constructor when a `Student` object is created. |
| `InstanceofOperator.java` | `java_Polymorphism/` | `instanceof` Operator | Checks object types at runtime against `Dog`, `Animal`, and `Object` using `instanceof`. |
| `AbstractClass.java` | `Java_Abstraction/` | Abstract Class | Defines an abstract class `Animal` with a constructor, abstract `sound()` method, and concrete `eat()` method implemented by `Dog`. |
| `AbstractionExample.java` | `Java_Abstraction/` | Abstraction (`ATM` Example) | Models an abstract `ATM` class with an abstract `withdraw()` method implemented by `SBI` and a concrete `checkBalance()` method. |
| `InterfaceExample.java` | `Java_Abstraction/` | Interfaces (`implements`) | Defines an `Animal` interface with `sound()` and `eat()` methods implemented by `Dog`. |
| `AbstractVsInterface.java` | `Java_Abstraction/` | Abstract Class + Interface | Shows a `Car` class extending abstract class `Vehicle` while also implementing the `MusicSystem` interface. |
| `MultipleInheritance.java` | `Java_Abstraction/` | Multiple Inheritance via Interfaces | Demonstrates `Child` implementing both `Father` and `Mother` interfaces to achieve multiple inheritance. |
| `DefaultMethod.java` | `Java_Abstraction/` | Interface `default` Method | Shows a `default` method with a body inside an interface (`Animal`) inherited directly by `Dog`. |
| `StaticInterface.java` | `Java_Abstraction/` | Interface `static` Method | Defines a `static void add()` method in `Calculator` interface and calls it via `Calculator.add()`. |
| `PrivateInterfaceMethod.java` | `Java_Abstraction/` | Interface `private` Method | Shows a `private` helper method inside `Message` interface called by a `default` method `show()`. |
| `InterfaceVariable.java` | `Java_Abstraction/` | Interface Variables | Demonstrates accessing an interface constant (`College.fees`), which is implicitly `public`, `static`, and `final`. |

## Topics Covered

### Java Basics & Variables
- Program structure and `main` method
- Variable declaration, initialization, and re-assignment
- Local, instance, and `static` variables
- Variable naming rules
- `char` / ASCII arithmetic and type casting

### Operators
- Arithmetic operators (`+`, `-`, `*`, `/`, `%`)
- Relational operators (`>`, `<`, `==`, `>=`, `<=`)
- Increment and decrement operators (`++`, `--`)
- `instanceof` operator

### Control Statements
- `if-else` statements
- `if-else-if` ladders
- `switch` statements with `case` and `default`

### Loops
- `for` loops (counting, sums, prime checking)
- `while` loops (digit counting, reversing a number)
- Nested `for` loops (star pattern printing)
- `break` statement

### Arrays, Strings & Regular Expressions
- 1D array traversal, finding minimum and maximum values (`Java_Array/`)
- String character inspection (`charAt`, `indexOf`, `Character.toLowerCase`) (`Java_string/`)
- Regular expression validation using `String.matches()` (`Java_Regexp/`)

### Object-Oriented Programming (OOP)
- Classes and objects (single and multiple objects)
- Methods (without parameters, with parameters, with return values)
- Method overloading and overriding (`@Override`)
- Constructors (default, no-argument, parameterized, overloading, constructor chaining)
- `static` variables, methods, and blocks
- `this` keyword (variable shadowing, method call, constructor call, passing/returning current object)
- Inheritance (single, multilevel, hierarchical)
- `super` keyword (parent variable, parent method, `super()` constructor call)
- Relationships: IS-A (`extends`, `instanceof`) and HAS-A (Aggregation and Composition)
- Encapsulation (`private` fields, getters/setters, validation) and Java packages (built-in and user-defined)
- Polymorphism (compile-time, runtime, dynamic binding, covariant return type, `final` keyword, instance initializer block)
- Abstraction and Interfaces (`abstract` classes, `implements`, multiple inheritance, `default`, `static`, and `private` interface methods, interface variables)

## How to Run the Programs

### 1. Install the JDK
Download and install the Java Development Kit (JDK) from [Oracle JDK](https://www.oracle.com/java/technologies/downloads/) or [Eclipse Temurin (Adoptium)](https://adoptium.net/).

### 2. Verify Java Installation
Open a terminal or command prompt and run:

```bash
java -version
javac -version
```

### 3. Open the Project
Open the `java_core` folder in **Visual Studio Code** (with the Extension Pack for Java) or any Java IDE.

### 4. Compile and Run a Program
Open a terminal inside the **root folder** (`java_core/`).

> **Important Note:** Many files in `java_oops/`, `java_Polymorphism/`, `Java_Abstraction/`, and `java_Encapsulation/` are independent learning examples that define helper classes with the same name (such as `Student`, `Calculator`, `Animal`, `Dog`, `Parent`, and `Child`) inside the same package. Because of this, you should compile and run files **individually** rather than compiling all files in a folder at once. (For `java_Encapsulation/Main.java`, compile and run it from the root folder as a non-packaged file: `javac -d bin java_Encapsulation/Main.java` and `java -cp bin Main`.)

#### Example 1: Running a root-level file (no package)
```bash
javac simple.java
java simple
```

#### Example 2: Running a packaged file (from the `java_core/` root folder)
```bash
javac java_control/example1.java
java java_control.example1
```

```bash
javac java_loop/example5.java
java java_loop.example5
```

```bash
javac java_oops/Main.java
java java_oops.Main
```

#### Example 3: Compiling into a separate output directory (recommended for `java_oops`)
To avoid overwriting `.class` files that share names like `Student.class`:

```bash
javac -d bin java_oops/example1.java
java -cp bin java_oops.example1
```

## Learning Order

If you are following this repository as a beginner, go in this order:

1. **Java Basics & Variables (Root)**
   - `simple.java` — Variable types, scope, and naming rules
   - `example.java` — Characters, ASCII values, and modulo arithmetic
2. **Control Statements (`java_control/`)**
   - `example1.java` -> `example2.java` -> `example3.java` — Decision-making with `if-else` and `if-else-if`
   - `java_loop/example7.java` — Multi-way branching with `switch`
3. **Loops (`java_loop/`)**
   - `example1.java` -> `example2.java` -> `example3.java` — `for` loops and `break`
   - `example4.java` -> `example5.java` — `while` loops for digit problems
   - `example6.java` — Nested loops and pattern printing
4. **Object-Oriented Programming (`java_oops/`)**
   - `example1.java` – `example2.java` — Classes and objects
   - `example3.java` – `example6.java` — Methods and method overloading
   - `example7.java` – `example11.java` — Constructors and constructor chaining
   - `example12.java` – `example14.java` — `static` variables, methods, and blocks
   - `example15.java` – `example19.java` — Uses of the `this` keyword
   - `example20.java` – `example23.java` — Types of inheritance
   - `example24.java` – `example26.java` — Uses of the `super` keyword
   - `example27.java` – `example30.java` — IS-A (`extends`, `instanceof`) and HAS-A (Aggregation, Composition)
   - `Main.java` — Combined real-world Employee Management example
5. **Encapsulation & Packages (`java_Encapsulation/`, `Java_Encapulation/`)**
   - `Encapsulation.java`, `Java_Encapulation/encapulation.java` — Private fields, getters/setters, and validation
   - `BuiltInPackage.java`, `Student.java`, `Main.java` — Built-in and user-defined packages
6. **Polymorphism (`java_Polymorphism/`)**
   - `MethodOverloading.java`, `MethodOverriding.java` — Compile-time and override basics
   - `RuntimePolymorphism.java`, `DynamicBinding.java`, `CovariantReturnType.java` — Runtime dispatch
   - `SuperKeyword.java`, `FinalKeyword.java`, `InstanceInitializerBlock.java`, `InstanceofOperator.java` — Related OOP keywords & blocks
7. **Abstraction & Interfaces (`Java_Abstraction/`)**
   - `AbstractClass.java`, `AbstractionExample.java` — Abstract classes
   - `InterfaceExample.java`, `AbstractVsInterface.java`, `MultipleInheritance.java` — Interfaces and multiple inheritance
   - `DefaultMethod.java`, `StaticInterface.java`, `PrivateInterfaceMethod.java`, `InterfaceVariable.java` — Modern interface features
8. **Arrays, Strings & Regex (`Java_Array/`, `Java_string/`, `Java_Regexp/`)**
   - `Java_Array/Main.java` -> `Java_string/Main.java` -> `Java_Regexp/Main.java`

## Author

Created as a personal Java Core learning repository.
