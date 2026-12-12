# Charles Barry Padilla: FOOP Portfolio

Grade 12 Pre-CS learner at Ateneo de Davao University Senior High School building practical problem-solving and programming foundations in Java.


*School:* Ateneo de Davao University Senior High School
*Course:* Fundamentals of Object-Oriented Programming (Java)
*School Year:* 2026-2027

---

## About Me

Hi! I'm *Charles*. I'm a Grade 12 student in the Pre-Computer Science pathway at Ateneo de Davao University Senior High School, working toward a college degree in computing to build a stable career abroad.

---

## Contents

- [My Programs](#my-programs)
- [My Journey in Pre-CS](#my-journey-in-pre-cs)
- [What I Learned in Each Topic](#what-i-learned-in-each-topic)
- [Final Reflection](#final-reflection)

---

## My Programs

| Folder | Hurtado tile | What's inside |
|---|---|---|
| [01-Java-Basics](01-Java-Basics) | Topic 1 | Variables, operators, print format, user input, WW1 and ST1 programs |
| [02-Control-Structures](02-Control-Structures) | Topic 2 | If-else, switch, loops, nested loops, WW2 and PT1 |
| [03-Methods-and-Arrays](03-Methods-and-Arrays) | Topic 3 | Methods and one-dimensional arrays |
| [04-Classes-and-Objects](04-Classes-and-Objects) | Topic 4 | Classes, objects, constructors, encapsulation |
| [05-Inheritance](05-Inheritance) | Topic 5 | Extends, super, overriding |

---

## My Journey in Pre-CS

### Before and after
Before this strand, I thought programming was mostly memorizing syntax rules and typing long blocks of code until something worked.
Now, programming for me is breaking real-world problems down into clear, testable steps by designing clean data structures, tracing edge cases, and building logic piece by piece.

### The program I'm proudest of
I'm proudest of my Point-of-Sale (POS) system and the CoopItem / Uniform / Book object-oriented programs. Separating data and behavior into distinct classes with encapsulated fields, constructors, and validation methods showed me how real software stays organized as it grows.

### The program that almost made me give up
The *E-Wallet Menu Program* and *Samal Day Trip Cost Calculator* gave me the toughest time at first. Between handling Scanner newline buffers, keeping exact decimal formatting (%.2f and column spacing), and preventing negative balances during loop iterations, small formatting or input mismatches caused test cases to fail until I traced every input line-by-line.

---

## What I Learned in Each Topic

### Topic 1: Java Basics
- *What I learned:* I learned how to declare typed variables (int, double, String, char, boolean), read user input with Scanner, use / and % for remainder math, cast integers to double for accurate averages, and format aligned columns with System.out.printf.
- *What was hard, and what helped:* In the *Official Org Shirt Order* and *Samal Day Trip Cost Calculator* activities, clearing the leftover newline buffer with sc.nextLine() after nextInt() and matching exact printf column widths (%-14s%12.2f) caused formatting mismatches at first. Checking the exact character widths in the sample output and tracing each Scanner call solved it.
- *My best program here:* [Samal Day Trip Cost Calculator](01-Java-Basics)

### Topic 2: Control Structures
- *What I learned:* I learned how to write multi-branch if-else-if ladders, switch statements with break and default, sentinel-controlled while loops, and nested for loops with continue statements.
- *What was hard, and what helped:* In the *E-Wallet Menu Program* and *Classroom Seat Plan* activities, checking whether a payment exceeded the current balance before subtracting, and keeping the seat counter outside the inner loop so numbers did not reset on every row, took careful tracing. Testing small inputs on paper (like a 2x3 seat grid) before coding made the loop logic click.
- *My best program here:* [E-Wallet Menu Program](02-Control-Structures)

### Topic 3: Methods and Arrays
- *What I learned:* I learned how to organize repeated calculations into separate methods with clear parameters and return values, and how to store and iterate through collections of data using one-dimensional arrays instead of separate variables.
- *What was hard, and what helped:* Keeping array index bounds (0 to length - 1) accurate and passing arrays cleanly into helper methods during array-processing exercises caused out-of-bounds errors early on. Writing out the method headers first and tracing loop index values step by step helped prevent those bugs.
- *My best program here:* [Methods and Arrays Folder](03-Methods-and-Arrays)

### Topic 4: Classes and Objects
- *What I learned:* I learned how to design custom classes with private attributes, parameterized constructors using this, getter methods, validated setter methods, and helper methods like showInfo() instantiated from Main.java.
- *What was hard, and what helped:* In the **School Coop Supply Tracker (CoopItem.java and Main.java)** activity, keeping price validation (price > 0) encapsulated inside setPrice() rather than in Main.java and coordinating across two separate .java files required careful attention. Following the class specification checklist method by method kept everything aligned.
- *My best program here:* [CoopItem.java and Main.java](04-Classes-and-Objects)

### Topic 5: Inheritance
- *What I learned:* I learned how to reuse shared attributes (name, price) and methods across related classes by extending a parent class (CoopItem) into child classes (Uniform and Book), calling super(name, price) in child constructors, and overriding showInfo() with super.showInfo().
- *What was hard, and what helped:* In the **School Coop Inheritance (CoopItem, Uniform, Book)** activity, remembering that super(...) must be the very first line in a subclass constructor and enforcing valid size checks (S, M, L, XL) inside Uniform.setSize() took careful debugging. Drawing out the parent-child hierarchy before writing the three files made the structure clear.
- *My best program here:* [CoopItem, Uniform, and Book Hierarchy](05-Inheritance)

---

## Final Reflection

### Did Pre-CS help me choose my college course?
Pre-CS helped clarify my college direction from a practical standpoint rather than just personal passion. To be honest, I don't think coding is something I naturally love, since my childhood dream was always to become a forensic scientist. However, breaking into forensic science and securing a stable, long-term position in that field is extremely difficult without strong connections. Because of the opportunities my mother has made possible for me to study and work outside the country, pursuing a computing or IT course is the most realistic and dependable path toward stability. Even if programming isn't my original dream, Pre-CS gave me a clear look at what the coursework demands and proved that I can discipline myself to learn the logic, debug problems, and get the job done.

### My advice to an incoming Grade 11 Pre-CS learner
Trace your inputs and outputs on paper before you start typing, especially when Scanner mixes numbers and text or when nested loops track counters. Save and run your code after every small section you write instead of waiting until the end, because catching one syntax or logic bug early is much easier than hunting through an entire finished file.
