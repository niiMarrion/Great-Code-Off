package com.version1;

import java.util.Arrays;

public class GridSolverC4 {

    static int[][] grid = new int[5][5];
    static boolean[] used = new boolean[26];
    static boolean found = false;

    public static void main(String[] args) {

        // Fixed center = 13
        grid[2][2] = 13;
        used[13] = true;

        solve(0, 0);

        if (!found) {
            System.out.println("No solution found.");
        }

    }

    static void solve(int r, int c) {
        if (found) return;

        if (r == 5) {
            // All rows completed → check C3 (prime sum even)
            if (primeSumEven()) {
                // Output ONLY Grid(5,5)
                System.out.println(grid[4][4]);
                found = true;
            }
            return;
        }

        int nr = r, nc = c + 1;
        if (nc == 5) { nr = r + 1; nc = 0; }

        // Skip fixed center
        if (r == 2 && c == 2) {
            solve(nr, nc);
            return;
        }

        for (int val = 1; val <= 25; val++) {
            if (used[val]) continue;
            if (!valid(r, c, val)) continue;

            grid[r][c] = val;
            used[val] = true;

            // C4: If completing row 1, median must be 14
            if (r == 0 && c == 4) {
                if (!row1Median14()) {
                    used[val] = false;
                    grid[r][c] = 0;
                    continue;
                }
            }

            solve(nr, nc);

            used[val] = false;
            grid[r][c] = 0;
        }
    }

    static boolean valid(int r, int c, int val) {
        // C1: orthogonal no consecutive
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i], nc = c + dc[i];
            if (in(nr, nc) && grid[nr][nc] != 0) {
                if (Math.abs(grid[nr][nc] - val) == 1) return false;
            }
        }

        // C2: diagonal no diff = 2
        int[] drd = {-1, -1, 1, 1};
        int[] dcd = {-1, 1, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nr = r + drd[i], nc = c + dcd[i];
            if (in(nr, nc) && grid[nr][nc] != 0) {
                if (Math.abs(grid[nr][nc] - val) == 2) return false;
            }
        }

        return true;
    }

    static boolean in(int r, int c) {
        return r >= 0 && r < 5 && c >= 0 && c < 5;
    }

    static boolean row1Median14() {
        int[] row = Arrays.copyOf(grid[0], 5);
        Arrays.sort(row);
        return row[2] == 14;
    }

    // C3: prime-numbered cells sum even
    static boolean primeSumEven() {
        int[][] pcs = {
                {0,1},{0,3},{1,0},{1,2},{2,1},{2,3},{3,0},{3,2},{4,1},{4,3}
        };
        int sum = 0;
        for (int[] p : pcs) sum += grid[p[0]][p[1]];
        return sum % 2 == 0;
    }
}

