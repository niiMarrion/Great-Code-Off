package com.version1;

import static com.version1.Grid.*;

public class Main {
    public static void main(String[] args) {

        Grid grid = new Grid();


        grid.grid[2][2] = 13;
        used[13] = true;

        solve(0, 0);

        if (!found) {
            System.out.println("No solution found.");
        }
    }
}

