/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */
public class ChessGame {

    /**
     * @param args the command line arguments
     */
    Board board;

    // Constructor
    public ChessGame() {
        board = new Board();
        new ChessGUI(board);
    }

    public static void main(String[] args) {
        // TODO code application logic here
        new FirstPage();
    }
}