package com.sudoku.logic;

import com.sudoku.model.VerificationState;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class SudokuVerifier {

  public VerificationResult verify(int[][] board) {

    if (hasZeros(board)) {
      return new VerificationResult(VerificationState.INCOMPLETE, new ArrayList<>());
    }

    List<String> invalidPositions = new ArrayList<>();

    for (int row = 0; row < 9; row++) {
      List<String> rowInvalid = checkRow(board, row);
      invalidPositions.addAll(rowInvalid);
    }

    for (int col = 0; col < 9; col++) {
      List<String> colInvalid = checkColumn(board, col);
      invalidPositions.addAll(colInvalid);
    }

    for (int boxRow = 0; boxRow < 3; boxRow++) {
      for (int boxCol = 0; boxCol < 3; boxCol++) {
        List<String> boxInvalid = checkBox(board, boxRow, boxCol);
        invalidPositions.addAll(boxInvalid);
      }
    }

    if (invalidPositions.isEmpty()) {
      return new VerificationResult(VerificationState.VALID, new ArrayList<>());
    }

    return new VerificationResult(VerificationState.INVALID, invalidPositions);
  }

  private boolean hasZeros(int[][] board) {
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        if (board[r][c] == 0) {
          return true;
        }
      }
    }
    return false;
  }

  private List<String> checkRow(int[][] board, int row) {
    List<String> invalid = new ArrayList<>();
    Set<Integer> seen = new HashSet<>();

    for (int col = 0; col < 9; col++) {
      int cell = board[row][col];
      if (cell != 0)
        if (!seen.add(cell))
          invalid.add(row + "," + col);
    }
    return invalid;
  }

  private List<String> checkColumn(int[][] board, int col) {
    List<String> invalid = new ArrayList<>();
    Set<Integer> seen = new HashSet<>();

    for (int row = 0; row < 9; row++) {
      int cell = board[row][col];
      if (cell != 0)
        if (!seen.add(cell))
          invalid.add(row + "," + col);
    }
    return invalid;
  }

  private List<String> checkBox(int[][] board, int boxRow, int boxCol) {
    List<String> invalid = new ArrayList<>();
    Set<Integer> seen = new HashSet<>();

    for (int row = boxRow * 3; row < boxRow * 3 + 3; row++) {
      for (int col = boxCol * 3; col < boxCol * 3 + 3; col++) {
        int cell = board[row][col];
        if (cell != 0)
          if (!seen.add(cell))
            invalid.add(row + "," + col);
      }
    }
    return invalid;
  }

  public static class VerificationResult {
    private final VerificationState state;
    private final List<String> invalidPositions;

    public VerificationResult(VerificationState state, List<String> invalidPositions) {
      this.state = state;
      this.invalidPositions = invalidPositions;
    }

    public VerificationState getState() {
      return state;
    }

    public List<String> getInvalidPositions() {
      return invalidPositions;
    }

    public String toFormattedString() {
      if (state == VerificationState.VALID)
        return "valid";
      else if (state == VerificationState.INCOMPLETE)
        return "incomplete";
      else
        return "invalid " + String.join(" ", invalidPositions);
    }
  }
}