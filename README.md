<p align="center">
  <img src="images/logo.png" width="200">
</p>

# Sports Tournament Bracket System

<p align="center">A Java console application that automates tournament bracket management for different sports.</p>

**OOP 101 - Object-Oriented Programming** | Batangas State University - The National Engineering University, Alangilan Campus
College of Informatics and Computing Sciences | 1st Semester, AY 2026-2027

---

## Team Information

**Team Name:** One of The Girls<br>
**Team Number:** 2<br>
**Section:** IT-2107

| No. | SR-Code | Name | GitHub Username | Role |
|-----|---------|------|-----------------|------|
| 2 | 25-06212 | Romasanta, Princess Danica L. | princessdanicaromasanta | Integration in Main Class |
| 3 | 25-01700 | Soriano, Kervin R. | SorianoKR | OOP Logic & Algorithms |

---

## About the Project

Tournament organizers still rely on spreadsheets and paper-based systems to manage brackets and match results. This is time-consuming and prone to human error, such as miscalculated winners and incorrect participant advancement. Each sport also has different scoring rules, which makes manual tracking even harder.

This project is a Java-based application that automatically generates brackets, determines winners using sport-specific rules, and tracks results and standings.

### Objectives

1. Create an automated bracket generation system that eliminates manual tournament set-up.
2. Implement sports-specific winner determination logic using polymorphism.
3. Provide real-time leaderboard and statistics tracking.
4. Manage match results and automatic winner advancement.
5. Demonstrate key OOP concepts: inheritance, polymorphism, encapsulation, and abstraction.

### Target Users

| Target User | How They Will Use the System |
|-------------|------------------------------|
| Tournament Organizers | Create tournaments, add participants, generate brackets, input match results, and view live leaderboards |
| Athletes | View match schedule, check bracket position, see results, and track win/loss records |
| Sports Clubs | Manage tournaments, monitor bracket progression, and view final rankings |
| Spectators | View bracket updates, check match schedules, and follow tournament progress |

---

## Features

- [x] Tournament Creation (select sport type and number of participants)
- [x] Participant Management (add, edit, and manage athlete/team information)
- [x] Automatic Bracket Generation (match pairings organized into rounds)
- [x] Match Management (input results and automatically determine winners)
- [x] Leaderboard and Statistics (athlete/team records and performance)

**Supported sports:** Soccer, Basketball, Chess, Badminton

---

## Java and OOP Concepts

| OOP Concept | How It Is Used |
|-------------|----------------|
| Classes and Objects | `Athlete`, `Team`, `Match`, `Round`, and `Tournament` represent real-world entities |
| Methods | `addWin()`, `generateBracket()`, `updateMatch()`, `determineWinner()` |
| Encapsulation | Private attributes with public getters/setters |
| Inheritance | `Sport` is an abstract class with subclasses `Soccer`, `Basketball`, `Chess`, and `Badminton` |
| Polymorphism | Each sport overrides `determineWinner()` for its own scoring rules |
| Abstraction | The abstract `Sport` class hides winner-determination details from `Tournament` |
| Exception Handling | Input validation for invalid match results and tournament operations |
| Arrays/Data Handling | `ArrayList` manages participants, matches, rounds, and tournament data |

---

## Proposed Classes

| Class | Purpose | Main Attributes | Main Methods |
|-------|---------|-----------------|--------------|
| `Athlete` | A participant in the tournament | name, number, wins, losses, points, score | `addWin()`, `addLoss()`, `addPoints()` |
| `Team` | A group of athletes competing together | name, members, wins, losses, totalPoints | `addMember()`, `removeMember()`, `getMembers()`, `addWin()`, `addLoss()` |
| `Sport` | Base class for sport-specific winner logic | sportName | `determineWinner()`, `formatScore()` |
| `Match` | A single game between two athletes/teams | player1, player2, score1, score2, winner, sport, isCompleted | `setResult()`, `getWinner()` |
| `Tournament` | Main class managing tournament operations | name, sport, participants, rounds, champion | `generateBracket()`, `updateMatch()`, `displayBracket()`, `displayLeaderboard()` |

> The classes may change as the project is developed.

---

## Program Flow

1. Start
2. Create Tournament
3. Add Participants
4. Generate Bracket
5. Display Bracket
6. Enter Match Results
7. Determine Winner (using sport-specific logic)
8. Update Statistics
9. Advance Winner to Next Round
10. Repeat until a Champion is decided
11. Display Final Results and Leaderboard
12. Exit

---

## How to Run

1. Clone the repository:
   ```bash
   git clone https://github.com/aeliyyy/OOP101-SportsTournamentBracketSystem.git
   ```
2. Open the project folder in your IDE (or terminal).
3. Compile the files:
   ```bash
   javac *.java
   ```
4. Run the program:
   ```bash
   java Main
   ```

Make sure you have the **Java Development Kit (JDK)** installed. Run the `Main.java` file using the terminal.

---

## Sample Code

```java
public class Main {
    public static void main(String[] args) {
        System.out.println("Hello, World!");
    }
}
```

---

## Development Schedule

| Week | Activity | Expected Output |
|------|----------|-----------------|
| Week 1 | Planning and requirements | Project proposal |
| Week 2 | System and class design | Class/UML diagram |
| Week 3 | Initial coding | Basic classes |
| Week 4-5 | Feature development | Working features |
| Week 6 | OOP implementation | Completed OOP features |
| Week 7 | Testing and debugging | Tested application |
| Week 8 | Documentation and presentation | Final project |

---

## Project Limitations

The following are **not** included in the project scope:

- ~~GUI / Graphical User Interface~~ (console-based only)
- ~~Database persistence~~ (in-memory data only)
- ~~Network/multiplayer functionality~~
- ~~Mobile application version~~
- ~~Advanced analytics and predictive features~~
- ~~User authentication/login system~~
- ~~Tournament history file export~~

---

## Instructor

Ms. Fatima Marie P. Agdon, MSCS
