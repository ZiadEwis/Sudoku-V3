package com.sudoku.solver;

import java.util.Iterator;

public class PermutationIterator implements Iterator<int[]> {
  private final int numPositions;
  private final int[] currentCombination;
  private boolean hasNext;

  private static final int MAX_VALUE = 9;

  public PermutationIterator(int numPositions) {

  }

  @Override
  public boolean hasNext() {
    return hasNext;
  }

  @Override
  public int[] next() {
    return null;
  }

  private void advance() {

  }
}