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
        this.verifier = new SudokuVerifier();
        this.storage = new StorageManager();

        this.solver = new SudokuSolver(verifier);
        this.generator = new GameGenerator(verifier, storage);
    }

    @Override
    public Catalog getCatalog() {
        boolean resumeAvailable = storage.hasCurrentGame();
        boolean newGameAvailable = storage.hasAllDifficulties();

        return new Catalog(resumeAvailable, newGameAvailable);
    }

    @Override
    public Game getGame(DifficultyEnum level) throws NotFoundException {
        try {
            int[][] loadedBoard = storage.loadGame(level);
            return new Game(loadedBoard);
        } catch (IOException e) {
            throw new NotFoundException("No game found for difficulty: " + level);
        }
    }

    @Override
    public Game getCurrentGame() throws NotFoundException {
        try {
            int[][] savedState = storage.loadCurrentGame();
            return new Game(savedState);
        } catch (IOException e) {
            throw new NotFoundException("No current game found");
        }
    }

    @Override
    public void driveGames(Game sourceGame) throws SolutionInvalidException {
        int[][] seedBoard = sourceGame.getBoard();
        try {
            generator.generateFromSolved(seedBoard);
        } catch (IOException ex) {
            throw new SolutionInvalidException("Failed to generate games: " + ex.getMessage());
        }
    }

    @Override
    public String verifyGame(Game game) {
        return verifier.verify(game.getBoard()).toFormattedString();
    }

    @Override
    public int[][] solveGame(Game game) throws InvalidGameException {
        return solver.solve(game.getBoard());
    }

    @Override
    public void logUserAction(String userAction) throws IOException {
        // Expected format: "(x, y, newValue, oldValue)"
        String cleanInput = userAction.replace("(", "").replace(")", "").trim();
        String[] tokens = cleanInput.split(",");

        if (tokens.length != 4) {
            return; // invalid log format, ignore
        }

        int row = Integer.parseInt(tokens[0].trim());
        int col = Integer.parseInt(tokens[1].trim());
        int value = Integer.parseInt(tokens[2].trim());
        int previous = Integer.parseInt(tokens[3].trim());

        storage.logMove(row, col, value, previous);
    }

    @Override
    public void updateCurrentGame(Game game) throws IOException {
        storage.saveCurrentGame(game.getBoard());
    }

    @Override
    public int[] undoLastMove() throws IOException {
        return storage.undoLastMove();
    }

    @Override
    public void markGameComplete(DifficultyEnum difficulty) throws IOException {
        // Remove the specific difficulty file and clear the active session
        storage.deleteGame(difficulty);
        storage.clearCurrentGame();
    }
}
