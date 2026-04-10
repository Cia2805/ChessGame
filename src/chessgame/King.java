/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */

public class King extends Piece {

    public King(String color, int row, int col) {
        super(color, row, col);
    }

    /*@Override
    public boolean isValidMove(int newRow, int newCol, Piece[][] board) {

        int rowDiff = Math.abs(row - newRow);
        int colDiff = Math.abs(col - newCol);

        return rowDiff <= 1 && colDiff <= 1;
    }*/
    @Override
    public boolean isValidMove(int newRow, int newCol, Piece[][] board) {

        int rowDiff = Math.abs(row - newRow);
        int colDiff = Math.abs(col - newCol);
        // Cannot stay on same square
        if (rowDiff == 0 && colDiff == 0) {
            return false;
        }
        // Must move only 1 square
        if (rowDiff <= 1 && colDiff <= 1) {
            Piece target = board[newRow][newCol];
            // If square is empty → valid
            if (target == null) {
                return true;
            }
            // If square has opponent piece → valid (capture)
            if (!target.getColor().equals(this.color)) {
                return true;
            }
        }
        return false;
    }
}
