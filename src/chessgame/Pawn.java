/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */

public class Pawn extends Piece {

    public Pawn(String color, int row, int col) {
        super(color, row, col);
    }

    @Override
    public boolean isValidMove(int newRow, int newCol, Piece[][] board) {

        int direction = color.equals("white") ? -1 : 1;

        // Move forward 1
        if (newCol == col && newRow == row + direction && board[newRow][newCol] == null) {
            return true;
        }

        // Move forward 2 (first move)
        if (newCol == col && newRow == row + 2 * direction &&
            board[row + direction][col] == null &&
            board[newRow][newCol] == null) {

            if ((color.equals("white") && row == 6) || (color.equals("black") && row == 1)) {
                return true;
            }
        }

        // Capture diagonally
        if (Math.abs(newCol - col) == 1 && newRow == row + direction) {

            Piece target = board[newRow][newCol];

            if (target != null && !target.getColor().equals(color)) {
                return true;
            }
        }

        return false;
    }
}

