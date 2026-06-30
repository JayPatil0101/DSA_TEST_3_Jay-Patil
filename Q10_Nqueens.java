package com.Jay;

public class Q10_Nqueens {
	static int[] board = new int[4];

    static boolean safe(int row, int col) {
        for (int i = 0; i < row; i++) {
            if (board[i] == col || Math.abs(board[i] - col) == Math.abs(i - row))
                return false;
        }
        return true;
    }

    static boolean solve(int row) {
        if (row == 4)
            return true;

        for (int col = 0; col < 4; col++) {
            if (safe(row, col)) {
                board[row] = col;
                if (solve(row + 1))
                    return true;
            }
        }
        return false;
    }

    public static void main(String[] args) {
        solve(0);
        for (int i = 0; i < 4; i++)
            System.out.println(i + " " + board[i]);
    }
}
