/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */

public class Queen extends Piece {

    public Queen(String color, int row, int col) {
        super(color, row, col);
    }
    @Override
    public boolean isValidMove(int newRow, int newCol, Piece[][] board) {

    // Cannot capture own piece
        if (board[newRow][newCol] != null &&
            board[newRow][newCol].getColor().equals(color)) {
            return false;
        }

        int rowDiff = newRow - row;
        int colDiff = newCol - col;

    // -------- Vertical Move --------
        if (col == newCol) {

            int step = rowDiff > 0 ? 1 : -1;

            for (int r = row + step; r != newRow; r += step) {
                if (board[r][col] != null) {
                    return false; // path blocked
                }
            }   
            return true;
        }

    // -------- Horizontal Move --------
        if (row == newRow) {

            int step = colDiff > 0 ? 1 : -1;

            for (int c = col + step; c != newCol; c += step) {
                if (board[row][c] != null) {
                    return false;
                }
            }
            return true;
        }

    // -------- Diagonal Move --------
        if (Math.abs(rowDiff) == Math.abs(colDiff)) {

            int rowStep = rowDiff > 0 ? 1 : -1;
            int colStep = colDiff > 0 ? 1 : -1;

            int r = row + rowStep;
            int c = col + colStep;

            while (r != newRow && c != newCol) {

                if (board[r][c] != null) {
                    return false;
                }

                r += rowStep;
                c += colStep;
            }

            return true;
        }

        return false;
    }
}
