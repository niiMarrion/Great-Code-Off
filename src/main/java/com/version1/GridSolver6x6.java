package com.version1;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class GridSolver6x6 {

    static int[][] grid = new int[6][6];
    static boolean[] used = new boolean[37];
    static boolean found = false;

    static Set<Integer> rookSet = new HashSet<>(Arrays.asList(1, 12, 24, 36));

    public static void main(String[] args) {

        // Fixed seed
        grid[0][0] = 1;
        used[1] = true;

        solve(0, 0);

        if (!found) System.out.println("No solution found.");
    }

    static void solve(int r, int c) {
        if (found) return;

        if (r == 6) {
            printSolution();
            found = true;
            return;
        }

        int nr = r, nc = c + 1;
        if (nc == 6) { nr = r + 1; nc = 0; }

        // Skip fixed cell (1,1)
        if (r == 0 && c == 0) {
            solve(nr, nc);
            return;
        }

        for (int val = 1; val <= 36; val++) {
            if (used[val]) continue;

            if (!valid(r, c, val)) continue;

            grid[r][c] = val;
            used[val] = true;

            solve(nr, nc);

            grid[r][c] = 0;
            used[val] = false;
        }
    }

    static boolean valid(int r, int c, int val) {

        // C1: Orthogonal adjacency cannot be consecutive
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i], nc = c + dc[i];
            if (in(nr, nc) && grid[nr][nc] != 0) {
                if (Math.abs(grid[nr][nc] - val) == 1) return false;
            }
        }

        // C5: rook constraint for numbers {1,12,24,36}
        if (rookSet.contains(val)) {

            // check row and column
            for (int i = 0; i < 6; i++) {
                // same row
                if (rookSet.contains(grid[r][i])) return false;
                // same column
                if (rookSet.contains(grid[i][c])) return false;
            }
        }

        return true;
    }

    static boolean in(int r, int c) {
        return r >= 0 && r < 6 && c >= 0 && c < 6;
    }

    static void printSolution() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 6; r++) {
            for (int c = 0; c < 6; c++) {
                sb.append(grid[r][c]);
                if (!(r == 5 && c == 5)) sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }
}

