package com.sudoku.solver;

import com.sudoku.logic.SudokuVerifier;
import com.sudoku.model.VerificationState;
import com.sudoku.exception.InvalidGameException;
import java.util.ArrayList;
import java.util.List;

public class SudokuSolver {
  private final SudokuVerifier verifier;

  public SudokuSolver(SudokuVerifier verifier) {

  }

  public int[][] solve(int[][] board) throws InvalidGameException {
    return null;
  }

  private List<int[]> findEmptyCells(int[][] board) {
    return null;
  }

  private boolean isValidCombination(int[][] board, List<int[]> emptyCells, int[] combination) {
    return false;
  }

  private int[][] buildSolution(List<int[]> emptyCells, int[] combination) {
    return null;
  }
}