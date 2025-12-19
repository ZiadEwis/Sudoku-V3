package com.sudoku.gui;

import com.sudoku.view.Controllable;
import com.sudoku.view.UserAction;
import com.sudoku.adapter.ControllerAdapter;
import com.sudoku.controller.SudokuController;
import com.sudoku.exception.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.IOException;

public class SudokuGUI extends JFrame {
  private Controllable controller;
  private JTextField[][] cells;
  private JButton verifyButton;
  private JButton solveButton;
  private JButton undoButton;
  private int[][] currentBoard;
  private char currentDifficulty;

  public SudokuGUI() {

  }

  private void initializeGame() {

  }

  private void askDifficulty() {

  }

  private void askForSourceFile() {

  }

  private void loadGame(char level) throws NotFoundException {

  }

  private void buildUI() {

  }

  private JPanel createGridPanel() {
    return null;
  }

  private JPanel createControlPanel() {
    return null;
  }

  private void updateSolveButton() {

  }

  private void verifyGame() {

  }

  private void solveGame() {

  }

  private void undoMove() {

  }

  private void showError(String message) {

  }

  public static void main(String[] args) {

  }
}