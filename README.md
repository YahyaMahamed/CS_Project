# 🎮 Tic Tac Toe Game – Java Swing

A desktop-based **Tic Tac Toe (XO) game** developed using **Java and Java Swing**. The project provides an interactive graphical user interface where players can challenge the computer in the classic 3×3 Tic Tac Toe game.

The application includes symbol selection, multiple rounds, score tracking, automatic winner detection, and a computer opponent that can find winning moves, block the player's potential wins, and choose random available cells.

## ✨ Features

- 🎮 Interactive Graphical User Interface (GUI).
- ❌ Choose to play as X or O.
- 🤖 Play against the Computer.
- 🧠 Computer opponent logic:
  - Finds possible winning moves.
  - Blocks the player's winning moves.
  - Selects a random available cell when no strategic move is available.
- 🏆 Automatic winner detection.
- 🤝 Draw detection.
- 📊 Score tracking for X and O.
- 🔄 Reset the game board.
- 🎯 Choose the number of rounds.
- 🏁 Display the final game result.
- 🚪 Exit confirmation dialog.

## 🛠️ Technologies Used

- **Java** – Main programming language.
- **Java Swing** – Graphical User Interface.
- **Java AWT** – GUI and event handling support.
- **NetBeans IDE** – Development environment.

## 📸 Screenshots

### 1. Main Game Interface

The main interface of the Tic Tac Toe application.

![Main Game Interface](screenshots/3.webp)

### 2. Winning Result

A message appears when the player or computer wins a round.

![Winning Result](screenshots/1.png)

### 3. Round Selection

Choose your preferred number of rounds before starting the game.

![Symbol Selection](screenshots/2.png)


## 🧠 Game Logic

The game uses several methods to manage gameplay:

| Method | Description |
|---|---|
| `startGame()` | Initializes the game and asks for player settings. |
| `askSymbol()` | Allows the player to choose X or O. |
| `askRounds()` | Gets the number of rounds from the player. |
| `playerMove()` | Handles the player's moves. |
| `computerMove()` | Handles the computer's moves. |
| `findWinningMove()` | Searches for winning or blocking moves. |
| `getWinner()` | Checks rows, columns, and diagonals for a winner. |
| `checkWinner()` | Handles winning, drawing, and round progression. |
| `updateScore()` | Updates the displayed scores. |
| `resetBoard()` | Clears the board for a new round. |
| `showFinalResult()` | Displays the final match result. |

## 🎯 How to Play

1. Launch the application.
2. Choose your symbol (X or O).
3. Enter the number of rounds.
4. Click an empty cell on the 3×3 board to make your move.
5. The computer automatically makes its move.
6. The round ends when a player wins or the board becomes full.
7. The score is updated after each round.
8. The final result appears when all rounds are completed.

## 🏆 Winning Rules

- Get three identical symbols horizontally to win.
- Get three identical symbols vertically to win.
- Get three identical symbols diagonally to win.
- If all nine cells are occupied without a winner, the round ends in a draw.

## 🚀 How to Run

### Requirements

- Java Development Kit (JDK).
- NetBeans IDE or another Java-compatible IDE.

### Steps

1. Clone the repository:

   ```bash
   git clone https://github.com/YahyaMahamed/CS_Project.git
   ```

2. Open the project in NetBeans IDE.
3. Locate the `TicTacToe.java` file.
4. Build the project.
5. Run the application.

## 📚 Learning Objectives

This project demonstrates practical applications of:

- Object-Oriented Programming (OOP).
- Java GUI Development.
- Event-Driven Programming.
- Arrays and Loops.
- Conditional Statements.
- Methods and Return Values.
- Random Number Generation.
- Basic Computer Decision-Making Logic.

## 📁 Project Structure

```text
CS_Project/
│
├── src/
│   └── TicTacToe.java
│
├── screenshots/
│   ├── main-menu.png
│   ├── game-board.png
│   ├── symbol-selection.png
│   ├── winning-result.png
│   ├── draw-result.png
│   └── final-score.png
│
├── README.md
└── ...
```

## 👨‍💻 Project Team

This project was developed by:

1. **Mina Philip**
2. **Youssef Hesham**
3. **Yehia Mahamed**

## 📌 Project Information

| Detail | Information |
|---|---|
| Project Name | Tic Tac Toe (XO) |
| Programming Language | Java |
| GUI Framework | Java Swing |
| IDE | NetBeans |
| Project Type | Desktop Application |
| Purpose | Educational Java Programming Project |

---

⭐ **If you find this project interesting, feel free to explore the source code!**
