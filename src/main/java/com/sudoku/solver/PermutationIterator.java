/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package solver;

import java.util.Iterator;

/**
 *
 * @author ERR0R
 */
public class PermutationIterator implements Iterator<int[]> {

    private final int index;
    private final int[] curCombination;
    private boolean hasNext;

    public PermutationIterator(int index) {
        if (index <= 0||index>5) {
            throw new IllegalArgumentException("Solver is bounded to 5 empty cells only");
        }
        this.index = index;
        this.curCombination = new int[index];
        for (int i=0; i<index;i++) {
            curCombination[i] = 1;
        }
        this.hasNext = true;
    }

    @Override
    public boolean hasNext() {
        return hasNext;
    }

    @Override
    public int[] next() {
        if(!hasNext){
            throw new IllegalStateException("No more combinations left");
        }
        int[] result=curCombination.clone();
        advance();
        return result;
    }

    private void advance() {
        int position=index- 1;

        while (position>=0) {
            if (curCombination[position]<9){
                curCombination[position]++;
                return;
            } else {
                curCombination[position]=1;
                position--;
            }
        }
        hasNext =false;
    }
}
