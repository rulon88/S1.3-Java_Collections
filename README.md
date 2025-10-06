# 🧾 Task 3 – Java Collections

## 📄 Description
This project contains the exercises from **Sprint 1 – Task 3 (Collections)**.  
The goal is to practice the main **Java Collections Framework** structures (`ArrayList`, `HashSet`, `HashMap`)  
and understand how to manage elements, avoid duplicates, and iterate through data efficiently.

The exercises are divided into **two levels**, applying both basic and OOP concepts.

---

## 💻 Technologies Used
- Java 17 or higher
- IntelliJ IDEA / Eclipse
- Java Collections Framework (`ArrayList`, `HashSet`, `HashMap`, `ListIterator`, `Comparator`, `TreeSet`)
- File I/O (`BufferedReader`, `BufferedWriter`)
- Random class for random selection

---

## 📋 Requirements

### 🔹 Level 1
**Objective:** Learn the behavior of lists, sets, and maps in Java.

#### 🧩 Exercise 1
- Create a class called `Month` with an attribute `name`.
- Add 11 `Month` objects to an `ArrayList`, excluding “August”.
- Insert “August” in its correct position and verify that the list maintains the correct order.
- Convert the `ArrayList` into a `HashSet` to ensure no duplicates are allowed.
- Iterate the list using both a `for` loop and an `Iterator`.

#### 🧩 Exercise 2
- Create and fill a `List<Integer>`.
- Create a second `List<Integer>` and insert the elements of the first list in reverse order.
- Use a `ListIterator` to perform the iteration and insertion.

#### 🧩 Exercise 3
- Read data from `countries.txt`, which contains countries and capitals.
- Store them in a `HashMap<String, String>`.
- Ask the user’s name and randomly display a country 10 times.
- The user must type the corresponding capital:
    - If correct → add 1 point.
- After the 10 questions, save the result in `classification.txt`  
  with the user’s name and score.

---

### 🔹 Level 2
**Objective:** Practice object comparison and data ordering.

#### 🧩 Exercise 1
- Create a class `Restaurant` with attributes `name` and `rating`.
- Prevent duplicate entries (same name and same rating) using a `HashSet`.
- Restaurants can have the same name only if the rating differs.

#### 🧩 Exercise 2
- Modify the previous program to sort `Restaurant` objects  
  alphabetically by `name` and by `rating` in descending order.
- Use a `Comparator` or a `TreeSet` to implement this ordering.

---

## ▶️ Execution
Run the corresponding `Main` class for each exercise:
- `/level01/exercise01/application/Main.java`
- `/level01/exercise02/application/Main.java`
- `/level01/exercise03/application/Main.java`
- `/level02/exercise01/application/Main.java`

Make sure the file `countries.txt` is located in the `resources` folder for Exercise 3.

---

## 🌐 Deployment
The project is intended for educational purposes.  
You can compile and run each exercise directly from IntelliJ or Eclipse.

```bash
# Compile and run from terminal
javac Main.java
java Main
```

---

## 🤝 Contributions
- Exercises based on IT Academy’s Java Backend specialization.
- Implemented according to the **Best Practices document from Sprint 0**.
- Code written in English following clean structure and conventions.
- Peer-reviewed under the IT Academy P2P review process.

---

## 📦 Repository
You can find the source code on GitHub:  
🔗 [https://github.com/rulon88/S1.3-Java_Collections](https://github.com/rulon88/S1.3-Java_Collections)

---

## ✅ Author Notes
This project reinforces key concepts of the **Java Collections Framework**:
- Dynamic data structures (`ArrayList`, `HashSet`, `HashMap`)
- Iteration and data order
- Duplicate prevention and sorting using `Comparator`

It also integrates file management and randomization to create interactive console applications.

Happy coding 🚀  
**Author:** *Emiliano Negro*
