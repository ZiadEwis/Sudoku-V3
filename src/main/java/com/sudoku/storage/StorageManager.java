package com.sudoku.storage;

import com.sudoku.model.DifficultyEnum;
import java.io.*;
import java.nio.file.*;
import java.util.ArrayList;
import java.util.List;

public class StorageManager {
  private static final String BASE_DIR = "sudoku_games";
  private static final String CURRENT_DIR = "current";
  private static final String LOG_FILE = "game.log";
  private static final String GAME_FILE = "game.txt";

  private final Path basePath;

  public StorageManager() {

  }

  private void initializeDirectories() {

  }

  public void saveGame(DifficultyEnum difficulty, int[][] board) throws IOException {

  }

  public void saveCurrentGame(int[][] board) throws IOException {

  }

  public int[][] loadCurrentGame() throws IOException {
    return null;
  }

  public int[][] loadGame(DifficultyEnum difficulty) throws IOException {
    return null;
  }

  public void deleteGame(DifficultyEnum difficulty) throws IOException {

  }

  public void clearCurrentGame() throws IOException {

  }

  public boolean hasCurrentGame() {
    return false;
  }

  public boolean hasAllDifficulties() {
    return false;
  }

  private void writeBoardToFile(int[][] board, Path filePath) throws IOException {

  }

  private int[][] readBoardFromFile(Path filePath) throws IOException {
    return null;
  }

  private List<Path> listGameFiles(Path directory) throws IOException {
    return null;
  }

  public void logMove(int x, int y, int newValue, int oldValue) throws IOException {

  }

  public int[] undoLastMove() throws IOException {
    return null;
  }
}