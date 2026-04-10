/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */
/*public class Rook {
    
}*/
public class Rook extends Piece {
    // Constructor
    public Rook(String color, int row, int col) {
        super(color, row, col);
    }

    // Must implement abstract method
    @Override
    public boolean isValidMove(int newRow, int newCol, Piece[][] board) {       
        // Cannot stay in same place
        if (newRow == row && newCol == col) {
            return false;
        }
        // Must move in straight line
        if (newRow != row && newCol != col) {
            return false;
        }
        // Moving horizontally
        if (newRow == row) {
            int step = (newCol > col) ? 1 : -1;
            for (int c = col + step; c != newCol; c += step) {
                if (board[row][c] != null) {
                    return false; // piece blocking
                }
            }   
        }
        // Moving vertically
        if (newCol == col) {
            int step = (newRow > row) ? 1 : -1;
            for (int r = row + step; r != newRow; r += step) {
                if (board[r][col] != null) {
                    return false; // piece blocking
                }
            }
        }
        // Cannot capture own piece
        if (board[newRow][newCol] != null &&
            board[newRow][newCol].getColor().equals(this.color)) {
            return false;
        }
        return true;        
    }
}
