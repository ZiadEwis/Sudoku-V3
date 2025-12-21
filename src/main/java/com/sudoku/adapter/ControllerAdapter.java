package com.sudoku.adapter;

import com.sudoku.view.Controllable;
import com.sudoku.view.UserAction;
import com.sudoku.facade.Viewable;
import com.sudoku.model.*;
import com.sudoku.exception.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.List;

public class ControllerAdapter implements Controllable {
  // Reference to the main application controller
  private final Viewable controller;

  public ControllerAdapter(Viewable controller) {
    this.controller = controller;
  }

  @Override
  public boolean[] getCatalog() {
    Catalog info = controller.getCatalog();
    return new boolean[] {
            info.hasCurrent(),
            info.hasAllModes()
    };
  }

  @Override
  public int[][] getGame(char level) throws NotFoundException {
    if (level == 'c') {
      return controller.getCurrentGame().getBoard();
    }

    DifficultyEnum difficulty = null;
    if (level == 'e') difficulty = DifficultyEnum.EASY;
    else if (level == 'm') difficulty = DifficultyEnum.MEDIUM;
    else if (level == 'h') difficulty = DifficultyEnum.HARD;

    if (difficulty == null) {
      throw new NotFoundException("Invalid difficulty level: " + level);
    }

    return controller.getGame(difficulty).getBoard();
  }

  @Override
  public void driveGames(String sourcePath) throws SolutionInvalidException {
    try {
      int[][] loadedBoard = loadBoardFromFile(sourcePath);
      controller.driveGames(new Game(loadedBoard));
    } catch (IOException e) {
      throw new SolutionInvalidException("Failed to load source file: " + e.getMessage());
    }
  }

  @Override
  public boolean[][] verifyGame(int[][] game) {
    String feedback = controller.verifyGame(new Game(game));

    boolean[][] cellStatus = new boolean[9][9];
    for (boolean[] row : cellStatus) {
      Arrays.fill(row, true);
    }

    if (feedback != null && feedback.startsWith("invalid")) {
      String[] tokens = feedback.split(" ");

      for (int i = 1; i < tokens.length; i++) {
        String[] pos = tokens[i].split(",");
        if (pos.length == 2) {
          int r = Integer.parseInt(pos[0]);
          int c = Integer.parseInt(pos[1]);
          cellStatus[r][c] = false;
        }
      }
    }

    return cellStatus;
  }

  @Override
  public int[][] solveGame(int[][] game) throws InvalidGameException {
    return controller.solveGame(new Game(game));
  }

  @Override
  public void logUserAction(UserAction userAction) throws IOException {
    controller.logUserAction(userAction.toString());
  }

  @Override
  public void updateCurrentGame(int[][] game) throws IOException {
    controller.updateCurrentGame(new Game(game));
  }

  @Override
  public int[] undoLastMove() throws IOException {
    return controller.undoLastMove();
  }

  @Override
  public void markGameComplete(char level) throws IOException {
    DifficultyEnum diff;
    switch (level) {
      case 'e': diff = DifficultyEnum.EASY; break;
      case 'm': diff = DifficultyEnum.MEDIUM; break;
      case 'h': diff = DifficultyEnum.HARD; break;
      default:
        throw new IOException("Invalid difficulty level: " + level);
    }
    controller.markGameComplete(diff);
  }

  private int[][] loadBoardFromFile(String path) throws IOException {
    List<String> lines = Files.readAllLines(Paths.get(path));

    if (lines.size() < 9) {
      throw new IOException("Invalid board file: insufficient rows");
    }

    int[][] board = new int[9][9];

    for (int r = 0; r < 9; r++) {
      String rowText = lines.get(r).trim();
      String[] cells = rowText.split("\\s+");

      if (cells.length != 9) {
        throw new IOException("Invalid board file: row " + r + " has " + cells.length + " values");
      }

      for (int c = 0; c < 9; c++) {
        board[r][c] = Integer.parseInt(cells[c]);
      }
    }

    return board;
  }
}
