/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */

public class Bishop extends Piece {

    // Constructor
    public Bishop(String color, int row, int col) {
        super(color, row, col);
    }

    @Override
    public boolean isValidMove(int newRow, int newCol, Piece[][] board) {

        // Bishop must move diagonally
        if (Math.abs(newRow - row) != Math.abs(newCol - col)) {
            return false;
        }

        // Cannot capture own piece
        if (board[newRow][newCol] != null &&
            board[newRow][newCol].getColor().equals(color)) {
            return false;
        }

        // Determine direction
        int rowStep = (newRow > row) ? 1 : -1;
        int colStep = (newCol > col) ? 1 : -1;

        int r = row + rowStep;
        int c = col + colStep;

        // Check if path is clear
        while (r != newRow && c != newCol) {
            if (board[r][c] != null) {
                return false; // Piece blocking
            }
            r += rowStep;
            c += colStep;
        }

        return true;
    }
}
