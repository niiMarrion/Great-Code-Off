package com.version1;

public class Grid {


    static int[][] grid = new int[5][5];
    static boolean[] used = new boolean[26];
    static boolean found = false;

    static void solve(int r, int c) {
        if (found) return;

        if (r == 5) {
            if (sumPrimeCellsEven()) {
                printSolution();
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

            used[val] = true;
            grid[r][c] = val;

            solve(nr, nc);

            used[val] = false;
            grid[r][c] = 0;
        }
    }

    static boolean valid(int r, int c, int val) {
        // C1: Orthogonal — no consecutive numbers
        int[] dr = {-1, 1, 0, 0};
        int[] dc = {0, 0, -1, 1};
        for (int i = 0; i < 4; i++) {
            int nr = r + dr[i], nc = c + dc[i];
            if (in(nr, nc) && grid[nr][nc] != 0) {
                if (Math.abs(grid[nr][nc] - val) == 1) return false;
            }
        }

        // C2: Diagonal — no diff == 2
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

    // C3: sum of 10 prime-numbered cells is even
    static boolean sumPrimeCellsEven() {
        int[][] primeCells = {
                {0,1},{0,3},{1,0},{1,2},{2,1},{2,3},{3,0},{3,2},{4,1},{4,3}
        };
        int sum = 0;
        for (int[] p : primeCells) {
            sum += grid[p[0]][p[1]];
        }
        return sum % 2 == 0;
    }

    static void printSolution() {
        StringBuilder sb = new StringBuilder();
        for (int r = 0; r < 5; r++) {
            for (int c = 0; c < 5; c++) {
                sb.append(grid[r][c]);
                if (!(r == 4 && c == 4)) sb.append(",");
            }
        }
        System.out.println(sb.toString());
    }
}
