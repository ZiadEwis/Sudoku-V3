package com.sudoku.adapter;

import com.sudoku.view.Controllable;
import com.sudoku.view.UserAction;
import com.sudoku.facade.Viewable;
import com.sudoku.model.*;
import com.sudoku.exception.*;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

public class ControllerAdapter implements Controllable {
  private final Viewable controller;

  public ControllerAdapter(Viewable controller) {

  }

  @Override
  public boolean[] getCatalog() {
    return null;
  }

  @Override
  public int[][] getGame(char level) throws NotFoundException {
    return null;
  }

  @Override
  public void driveGames(String sourcePath) throws SolutionInvalidException {

  }

  @Override
  public boolean[][] verifyGame(int[][] game) {
    return null;
  }

  @Override
  public int[][] solveGame(int[][] game) throws InvalidGameException {
    return null;
  }

  @Override
  public void logUserAction(UserAction userAction) throws IOException {

  }

  @Override
  public void updateCurrentGame(int[][] game) throws IOException {

  }

  @Override
  public int[] undoLastMove() throws IOException {
    return null;
  }

  @Override
  public void markGameComplete(char level) throws IOException {

  }

  private int[][] loadBoardFromFile(String path) throws IOException {
    return null;
  }
}