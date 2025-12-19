package com.sudoku.logic;

import com.sudoku.model.DifficultyEnum;
import com.sudoku.model.VerificationState;
import com.sudoku.exception.SolutionInvalidException;
import com.sudoku.storage.StorageManager;
import com.sudoku.util.RandomPairs;
import java.io.IOException;
import java.util.List;

public class GameGenerator {
  private final SudokuVerifier verifier;
  private final StorageManager storage;

  public GameGenerator(SudokuVerifier verifier, StorageManager storage) {

  }

  public void generateFromSolved(int[][] sourceSolution) throws SolutionInvalidException, IOException {

  }

  private void removeCells(int[][] board, List<int[]> positions) {

  }

  private int[][] cloneBoard(int[][] original) {
    return null;
  }
}