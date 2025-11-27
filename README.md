# Object-Oriented Programming Course

This repository contains homework assignments from my Object-Oriented Programming course at Free University of Tbilisi. The projects demonstrate core OOP principles, design patterns, and Java programming skills through progressively complex implementations.

## Course Focus

The coursework emphasizes:

- **Object-Oriented Design** - Encapsulation, inheritance, and polymorphism
- **Design Patterns** - Singleton, MVC, Observer patterns
- **Java Collections Framework** - HashMaps, HashSets, ArrayLists
- **Concurrency** - Multi-threading and synchronization
- **GUI Development** - Swing components and event handling
- **Database Integration** - JDBC and MySQL connectivity
- **Web Development** - Servlets, JSP, and web applications

## Homework Assignments

| HW | Project Name | Focus Areas |
|----|--------------|-------------|
| 1 | **CodeCamp Warmup** | String manipulation, collections, unit testing, generic types |
| 2 | **Tetris Game** | OOP design, immutable objects, rotation algorithms, game logic |
| 3 | **Sudoku Solver** | Recursive backtracking, constraint satisfaction, GUI programming |
| 4 | **Multi-threaded Banking** | Thread synchronization, producer-consumer pattern, concurrent data structures |
| 5 | **Web Store Application** | Servlets, JSP, session management, database integration, MVC architecture |

## Technical Details

### HW1: CodeCamp
Solved fundamental coding challenges focusing on:
- String processing and manipulation
- 2D grid operations (CharGrid, TetrisGrid)
- Hash-based algorithms for efficiency
- Generic collection classes (Taboo)
- Comprehensive JUnit testing

### HW2: Tetris
Built a complete Tetris implementation with:
- Piece representation and rotation mechanics
- Board state management
- Collision detection
- Fast rotation optimization using circular linked structures
- Efficient algorithm design for real-time gameplay

### HW3: Sudoku
Developed an intelligent Sudoku solver featuring:
- Constraint-based recursive search
- Heuristic optimization (most-constrained-first)
- Inner class design for Spot objects
- Swing GUI with real-time solving visualization
- Clean separation of game logic and presentation

### HW4: Multi-threaded Bank
Implemented concurrent transaction processing:
- BlockingQueue for thread communication
- Worker thread pool pattern
- Account synchronization to prevent race conditions
- Command-line interface
- Transaction throughput analysis

### HW5: Web Store
Created a full-featured e-commerce web application:
- Product catalog with MySQL backend
- User authentication system
- Shopping cart with session management
- Dynamic JSP pages
- Servlet-based request handling
- Tomcat deployment

## Technologies Used

**Core**
- Java (SE 8+)
- JUnit for testing
- Eclipse IDE

**GUI & Web**
- Swing (AWT)
- Java Servlets
- JavaServer Pages (JSP)
- Apache Tomcat

**Database**
- MySQL
- JDBC

**Concurrency**
- Java Threads
- java.util.concurrent package
- BlockingQueue

## Key Learning Outcomes

- Designing class hierarchies and APIs
- Writing testable, modular code
- Managing object lifecycles and immutability
- Implementing thread-safe concurrent programs
- Building database-backed web applications
- Applying algorithmic thinking to practical problems

## Running the Projects

Each homework has its own directory with specific instructions. Generally:

```bash
cd hw-0X
# For console applications:
javac *.java
java MainClass [arguments]

# For Eclipse projects:
# Import into Eclipse and run as Java Application
```

For web projects (HW5), deploy to Tomcat through Eclipse.

## Development Approach

All assignments followed software engineering best practices:
- **Test-Driven Development** - Extensive JUnit test coverage
- **Incremental Development** - Build and test in stages
- **Code Review** - Clean, readable, well-documented code
- **Design First** - Plan class structure before implementation

## Course Information

- **Institution:** Free University of Tbilisi
- **Academic Year:** 2024-2025
- **Based on:** Stanford CS108 curriculum

## Repository Structure

```
OOP-coursework/
│
├── hw-01/          # CodeCamp: Collections & Testing
├── hw-02/          # Tetris: Game Design & Algorithms  
├── hw-03/          # Sudoku: Recursion & GUI
├── hw-04/          # Bank: Multithreading & Concurrency
└- hw-05/          # Web Store: Servlets, JSP & Databases
```

