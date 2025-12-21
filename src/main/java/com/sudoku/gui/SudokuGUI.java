package com.sudoku.gui;

import com.sudoku.view.Controllable;
import com.sudoku.view.UserAction;
import com.sudoku.adapter.ControllerAdapter;
import com.sudoku.controller.SudokuController;
import com.sudoku.exception.*;

import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.io.File;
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
    super("Sudoku Challenge - Lab 10");
    
    this.controller = new ControllerAdapter(new SudokuController());
    this.cells = new JTextField[9][9];
    
    setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
    setSize(640, 720); 
    setLocationRelativeTo(null);
    
    SwingUtilities.invokeLater(this::initializeGame);
  }

  private void initializeGame() {
    boolean[] state = controller.getCatalog();
    boolean isGameInProgress = state[0];
    boolean areTemplatesLoaded = state[1];

    try {
      if (!areTemplatesLoaded) {
        askForSourceFile();
        areTemplatesLoaded = true; 
      }

      if (isGameInProgress) {
        loadGame('c');
      } else {
        askDifficulty();
      }
    } catch (Exception e) {
      showError("Initialization failed: " + e.getMessage());
      System.exit(1);
    }
  }

  private void askDifficulty() {
    Object[] levels = {"Easy", "Medium", "Hard"};
    
    int result = JOptionPane.showOptionDialog(
        this, 
        "Choose your puzzle difficulty:", 
        "New Game", 
        JOptionPane.YES_NO_CANCEL_OPTION, 
        JOptionPane.QUESTION_MESSAGE, 
        null, 
        levels, 
        levels[0]
    );

    char[] codes = {'e', 'm', 'h'};
    
    if (result >= 0 && result < codes.length) {
      try {
        loadGame(codes[result]);
      } catch (NotFoundException e) {
        showError("Selected difficulty not available.");
      }
    } else {
      System.exit(0);
    }
  }

  private void askForSourceFile() {
    while (true) {
      JFileChooser fc = new JFileChooser(System.getProperty("user.dir"));
      if (fc.showOpenDialog(this) != JFileChooser.APPROVE_OPTION) {
        System.exit(0);
      }

      try {
        controller.driveGames(fc.getSelectedFile().getAbsolutePath());
        JOptionPane.showMessageDialog(this, "Game templates generated.");
        break; // Exit loop on success
      } catch (SolutionInvalidException e) {
        showError("Invalid source file. Please select a valid Sudoku solution.");
      }
    }
  }

  private void loadGame(char level) throws NotFoundException {
    currentDifficulty = level;
    currentBoard = controller.getGame(level);
    
    if (isVisible()) setVisible(false);
    buildUI();
    setVisible(true);
  }

  private void buildUI() {
    getContentPane().removeAll();
    
    ((JPanel) getContentPane()).setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
    setLayout(new BorderLayout(10, 10));

    add(createGridPanel(), BorderLayout.CENTER);
    add(createControlPanel(), BorderLayout.SOUTH);
    
    revalidate();
  }

  private JPanel createGridPanel() {
    JPanel grid = new JPanel(new GridLayout(9, 9));
    
    for (int r = 0; r < 9; r++) {
      for (int c = 0; c < 9; c++) {
        JTextField f = new JTextField();
        cells[r][c] = f;
        
        int top = (r % 3 == 0) ? 2 : 1;
        int left = (c % 3 == 0) ? 2 : 1;
        int bottom = (r == 8) ? 2 : 0;
        int right = (c == 8) ? 2 : 0; 
        
        f.setBorder(BorderFactory.createMatteBorder(top, left, bottom, right, Color.BLACK));
        f.setHorizontalAlignment(JTextField.CENTER);
        f.setFont(new Font("Monospaced", Font.BOLD, 22));

        int val = currentBoard[r][c];
        if (val != 0) {
          f.setText(String.valueOf(val));
          f.setEditable(false);
          f.setBackground(Color.LIGHT_GRAY);
        } else {
          f.setBackground(Color.WHITE);
          final int row = r;
          final int col = c;
          
          f.addFocusListener(new FocusAdapter() {
            @Override
            public void focusLost(FocusEvent e) {
              try {
                String txt = f.getText().trim();
                int n = txt.isEmpty() ? 0 : Integer.parseInt(txt);
                int old = currentBoard[row][col];
                
                if (n != old) {
                  controller.logUserAction(new UserAction(row, col, n, old));
                  currentBoard[row][col] = n;
                  controller.updateCurrentGame(currentBoard);
                  updateSolveButton();
                }
              } catch (Exception ex) {
                f.setText(currentBoard[row][col] == 0 ? "" : String.valueOf(currentBoard[row][col]));
              }
            }
          });
          
          f.addKeyListener(new KeyAdapter() {
            public void keyTyped(KeyEvent e) {
               char k = e.getKeyChar();
               if (k < '1' || k > '9' || f.getText().length() > 0) {
                   e.consume();
               }
            }
          });
        }
        grid.add(f);
      }
    }
    return grid;
  }

  private JPanel createControlPanel() {
    JPanel box = new JPanel();
    box.setLayout(new BoxLayout(box, BoxLayout.X_AXIS));
    
    verifyButton = new JButton("Validate");
    solveButton = new JButton("Reveal");
    undoButton = new JButton("Undo");

    box.add(Box.createHorizontalGlue());
    box.add(verifyButton);
    box.add(Box.createHorizontalStrut(20));
    box.add(solveButton);
    box.add(Box.createHorizontalStrut(20));
    box.add(undoButton);
    box.add(Box.createHorizontalGlue());

    verifyButton.addActionListener(e -> verifyGame());
    solveButton.addActionListener(e -> solveGame());
    undoButton.addActionListener(e -> undoMove());

    updateSolveButton();
    return box;
  }

  private void updateSolveButton() {
    int count = 0;
    for (int i = 0; i < 9; i++) {
        for (int j = 0; j < 9; j++) {
            if (currentBoard[i][j] == 0) count++;
        }
    }
    // Only allow auto-solve when near the end (<= 5 empty)
    solveButton.setEnabled(count <= 5);
  }

  private void verifyGame() {
    boolean[][] status = controller.verifyGame(currentBoard);
    boolean hasErrors = false;
    boolean isComplete = true;

    for (int i = 0; i < 9; i++) {
      for (int j = 0; j < 9; j++) {
        JTextField cell = cells[i][j];
        if (currentBoard[i][j] == 0) isComplete = false;

        if (status[i][j]) {
            cell.setBackground(Color.PINK);
            hasErrors = true;
        } else {
            // Restore default color
            cell.setBackground(cell.isEditable() ? Color.WHITE : Color.LIGHT_GRAY);
        }
      }
    }

    if (!hasErrors && isComplete) {
      try {
        controller.markGameComplete(currentDifficulty);
        JOptionPane.showMessageDialog(this, "Success! Puzzle Solved.");
      } catch (IOException e) {
        showError("Save error: " + e.getMessage());
      }
    } else if (hasErrors) {
      JOptionPane.showMessageDialog(this, "Errors found (highlighted).", "Check", JOptionPane.WARNING_MESSAGE);
    } else {
      JOptionPane.showMessageDialog(this, "No errors found yet.");
    }
  }

  private void solveGame() {
    try {
      int[][] solved = controller.solveGame(currentBoard);
      
      for (int k = 0; k < 81; k++) {
        int r = k / 9;
        int c = k % 9;
        currentBoard[r][c] = solved[r][c];
        cells[r][c].setText(String.valueOf(solved[r][c]));
      }
      
      controller.markGameComplete(currentDifficulty);
    } catch (Exception e) {
      showError("Cannot solve: " + e.getMessage());
    }
  }

  private void undoMove() {
    try {
      int[] action = controller.undoLastMove();
      if (action != null) {
        int r = action[0];
        int c = action[1];
        int prevVal = action[3];

        currentBoard[r][c] = prevVal;
        cells[r][c].setText(prevVal == 0 ? "" : String.valueOf(prevVal));
        
        controller.updateCurrentGame(currentBoard);
        updateSolveButton();
      }
    } catch (IOException e) {
      showError("Undo failed: " + e.getMessage());
    }
  }

  private void showError(String message) {
    JOptionPane.showMessageDialog(this, message, "Error", JOptionPane.ERROR_MESSAGE);
  }

  public static void main(String[] args) {
    new SudokuGUI();
  }
}
