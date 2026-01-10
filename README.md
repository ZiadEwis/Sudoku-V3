# Sudoku Game

A fully-featured Sudoku game application built with **Java Swing**, featuring MVC architecture, design patterns, and multiple difficulty levels.

![Java](https://img.shields.io/badge/Java-11-orange)
![Maven](https://img.shields.io/badge/Maven-3.x-blue)

## Features

- **Three Difficulty Levels**: Easy, Medium, and Hard modes with varying numbers of pre-filled cells
- **Game Generation**: Automatically generates Sudoku puzzles from a valid solved board
- **Solution Verification**: Real-time validation of the current board state
- **Auto-Solve**: Built-in solver using permutation-based algorithm
- **Undo Functionality**: Track and undo user moves
- **Game Persistence**: Automatically saves progress and resumes unfinished games
- **Clean GUI**: Intuitive 9x9 grid interface with visual feedback for errors

## Project Structure

```
src/main/java/com/sudoku/
├── adapter/          # Adapter pattern implementations
│   └── ControllerAdapter.java
├── controller/       # Application controllers
│   └── SudokuController.java
├── exception/        # Custom exceptions
│   ├── InvalidGameException.java
│   ├── NotFoundException.java
│   └── SolutionInvalidException.java
├── facade/           # Facade interfaces
│   └── Viewable.java
├── gui/              # Swing GUI components
│   └── SudokuGUI.java
├── logic/            # Game logic
│   ├── GameGenerator.java
│   └── SudokuVerifier.java
├── model/            # Data models
│   ├── Catalog.java
│   ├── DifficultyEnum.java
│   ├── Game.java
│   └── VerificationState.java
├── solver/           # Sudoku solving algorithms
│   ├── PermutationIterator.java
│   └── SudokuSolver.java
├── storage/          # File storage management
│   └── StorageManager.java
├── util/             # Utility classes
│   └── RandomPairs.java
└── view/             # View interfaces
    ├── Controllable.java
    └── UserAction.java
```

## Design Patterns

- **MVC (Model-View-Controller)**: Separates game logic, data, and presentation
- **Adapter Pattern**: `ControllerAdapter` adapts the controller for the view
- **Facade Pattern**: Simplified interface for complex subsystems

## Requirements

- **Java**: 11 or higher
- **Maven**: 3.x

## Installation & Running

### Using Maven

1. **Clone the repository**:
   ```bash
   git clone https://github.com/ZiadEwis/Sudoku-V3.git
   cd Sudoku-V3
   ```

2. **Build the project**:
   ```bash
   mvn clean package
   ```

3. **Run the application**:
   ```bash
   java -jar target/sudoku-lab10.jar
   ```

### Using IDE

1. Import the project as a Maven project
2. Run `com.sudoku.gui.SudokuGUI` as the main class

## How to Play

1. **First Launch**: If no games exist, you'll be prompted to select a CSV file containing a valid solved Sudoku board (9x9 grid)
2. **Select Difficulty**: Choose between Easy, Medium, or Hard
3. **Play**: Click on empty cells and enter numbers 1-9
4. **Verify**: Click "Verify" to check your progress (invalid cells are highlighted in red)
5. **Solve**: Click "Solve" to auto-complete the puzzle
6. **Undo**: Click "Undo" to revert your last move

## Difficulty Levels

| Level  | Cells Removed | Description           |
|--------|---------------|-----------------------|
| Easy   | 10            | Good for beginners    |
| Medium | 20            | Moderate challenge    |
| Hard   | 25            | For experienced players |

## Game Storage

Games are stored in the `sudoku_games/` directory:
- `easy/` - Easy difficulty puzzles
- `medium/` - Medium difficulty puzzles
- `hard/` - Hard difficulty puzzles
- `incomplete/` - Current game in progress

## Technologies Used

- **Java 11** - Core programming language
- **Java Swing** - GUI framework
- **Maven** - Build automation and dependency management
- **JUnit 5** - Testing framework

## Author

Developed as part of Programming II coursework.


