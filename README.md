# LRU Cache in Java

This project implements an LRU (Least Recently Used) Cache in Java using a HashMap and a Doubly Linked List, achieving O(1) time complexity for both `get` and `put` operations.

It is structured as a **Maven project** and includes **JUnit tests** for verifying cache behavior. The project is fully **Linux-ready**.

---

## Features

- O(1) `get` and `put` operations using a HashMap + Doubly Linked List
- Correctly evicts the **least recently used item** when capacity is reached
- Includes **JUnit 5 tests** covering edge cases and eviction logic
- Built using **Maven**, easy to compile and test
- Clean, maintainable, and modular code

---

## Project Structure

## How to Run

1. Clone the repository:

```bash
git clone https://github.com/<your-username>/lru-cache.git
cd lru-cache
```

2. Compile and run the project using maven
mvn compile
mvn exec:java -Dexec.mainClass="com.gomolemo.lrucache.Main"

3. Run Tests
mvn test

You should see:
[INFO] BUILD SUCCESS

## Example Usage

```markdown
## Example Usage

LRUCache cache = new LRUCache(2);

cache.put(1, 1);
cache.put(2, 2);

System.out.println(cache.get(1)); // returns 1

cache.put(3, 3); // evicts key 2

System.out.println(cache.get(2)); // returns -1 (not found)

```

## Tech Stack

- Java 17+
- Maven
- JUnit 5
- Linux-ready

## Why this project

## Why This Project

- Shows understanding of **core data structures** (HashMap + Doubly Linked List)
- Demonstrates **algorithmic thinking** with O(1) operations
- Shows ability to use **industry-standard project setup** (Maven + tests)
- Unit testing demonstrates **good coding practices**




