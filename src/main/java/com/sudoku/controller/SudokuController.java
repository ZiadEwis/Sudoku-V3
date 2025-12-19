package com.sudoku.controller;

import com.sudoku.facade.Viewable;
import com.sudoku.model.*;
import com.sudoku.exception.*;
import com.sudoku.logic.*;
import com.sudoku.solver.*;
import com.sudoku.storage.StorageManager;
import java.io.IOException;

public class SudokuController implements Viewable {
  private final SudokuVerifier verifier;
  private final SudokuSolver solver;
  private final GameGenerator generator;
  private final StorageManager storage;

  public SudokuController() {

  }

  @Override
  public Catalog getCatalog() {
    return null;
  }

  @Override
  public Game getGame(DifficultyEnum level) throws NotFoundException {
    return null;
  }

  @Override
  public Game getCurrentGame() throws NotFoundException {
    return null;
  }

  @Override
  public void driveGames(Game sourceGame) throws SolutionInvalidException {

  }

  @Override
  public String verifyGame(Game game) {
    return null;
  }

  @Override
  public int[][] solveGame(Game game) throws InvalidGameException {
    return null;
  }

  @Override
  public void logUserAction(String userAction) throws IOException {

  }

  @Override
  public void updateCurrentGame(Game game) throws IOException {

  }

  @Override
  public int[] undoLastMove() throws IOException {
    return null;
  }

  @Override
  public void markGameComplete(DifficultyEnum difficulty) throws IOException {

  }
}