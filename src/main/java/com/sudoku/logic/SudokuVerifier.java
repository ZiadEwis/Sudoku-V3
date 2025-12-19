package com.sudoku.logic;

import com.sudoku.model.VerificationState;
import java.util.HashSet;
import java.util.Set;
import java.util.List;
import java.util.ArrayList;

public class SudokuVerifier {

  public VerificationResult verify(int[][] board) {
    return null;
  }

  private boolean hasZeros(int[][] board) {
    return false;
  }

  private List<String> checkRow(int[][] board, int row) {
    return null;
  }

  private List<String> checkColumn(int[][] board, int col) {
    return null;
  }

  private List<String> checkBox(int[][] board, int boxRow, int boxCol) {
    return null;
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
      return null;
    }
  }
}