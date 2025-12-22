/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.sudoku.util;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Random;
import java.util.Set;

/**
 *
 * @author ERR0R
 */
public class RandomPairs {

    private final int MAX_COORD_LEN = 9;
    private final int MAXPAIRS = MAX_COORD_LEN * MAX_COORD_LEN;
    private final Random random;

    public RandomPairs() {
        this.random = new Random(System.currentTimeMillis());
    }

    public List<int[]> generateDistinctPairs(int n) {
        if (n <0||n>MAXPAIRS) {
            throw new IllegalArgumentException(
                    "n must be between 0 and " +MAXPAIRS);// rannngeee
        }

        Set<Integer> used=new HashSet<>();
        List<int[]> result=new ArrayList<>(n);

        while (result.size()<n) {
            int x= random.nextInt(MAX_COORD_LEN);
            int y =random.nextInt(MAX_COORD_LEN);
            int key = x*(MAX_COORD_LEN+y); //randomeee keey
            if (used.add(key)) {
                result.add(new int[]{x, y});
            }
        }

        return result;
    }
}
