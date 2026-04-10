/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

import javax.swing.JFrame;
import javax.swing.*;
import java.awt.*;

/**
 *
 * @author Valencia
 */
public class ChessGUI extends JFrame {

    private JPanel boardPanel;
    private JButton[][] squares = new JButton[8][8];
    private Board board = new Board();
    private int selectedRow = -1;
    private int selectedCol = -1;   
    private String currentTurn = "white";
    private boolean gameOver = false;
    private int lastFromRow = -1;
    private int lastFromCol = -1;
    private int lastToRow = -1;
    private int lastToCol = -1;
    private JTextArea moveHistoryArea;
    private Timer timer;
    private int whiteTime = 300; // 5 minutes
    private int blackTime = 300;
    private JLabel whiteTimerLabel;
    private JLabel blackTimerLabel;   

    public ChessGUI(Board board) {

        this.board = board;
        setTitle("Chess Game");        
        setLayout(new BorderLayout());
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        
        boardPanel = new JPanel();
        boardPanel.setLayout(new GridLayout(8, 8));        
        setLayout(new BorderLayout());
        // 🔥 Top Panel (Restart + Turn Label later)        
        JButton restartButton = new JButton("Restart");
        restartButton.addActionListener(e -> {
        this.board = new Board();   // Reset board
        selectedRow = -1;
        selectedCol = -1;
        currentTurn = "white";
        //  Clear last move highlight
        lastFromRow = -1;
        lastFromCol = -1;
        lastToRow = -1;
        lastToCol = -1;
        whiteTime = 300;
        blackTime = 300;
        // Reset game state
        gameOver = false;
        // Restart timer
        timer.start();
        refreshBoard(this.board);
    });
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));   
        
        JButton backButton = new JButton("Back");
        backButton.addActionListener(e -> {
            timer.stop();     // stop timer
            dispose();        // close chess window
            new FirstPage();   // open your main menu
        });

        topPanel.add(restartButton);          
        topPanel.add(backButton); 
        
        // Create Timer Labels
        whiteTimerLabel = new JLabel("White: 05:00");
        blackTimerLabel = new JLabel("Black: 05:00");

        // Add them to top panel
        topPanel.add(whiteTimerLabel);
        topPanel.add(blackTimerLabel);
        // Add top panel to frame
        add(topPanel, BorderLayout.NORTH);
        
        // Create 8x8 board
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {

                JButton square = new JButton();
                squares[row][col] = square;                
                square.setFont(new Font("Segoe UI Symbol", Font.PLAIN, 40));
                square.setFocusPainted(false);
                square.setBorderPainted(false);
                square.setPreferredSize(new Dimension(80, 80));
                int currentRow = row;
                int currentCol = col;
                square.addActionListener(e ->handleClick(currentRow, currentCol, this.board)
            );


                // Set square colors
                if ((row + col) % 2 == 0) {
                    square.setBackground(Color.WHITE);
                } else {
                    square.setBackground(Color.GRAY);
                }

                boardPanel.add(square);
            }
        }
        
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBorder(BorderFactory.createEmptyBorder(30, 30, 30, 30));
        wrapper.add(boardPanel);

        add(wrapper, BorderLayout.CENTER);
        // 🔥 Move History Panel
        moveHistoryArea = new JTextArea(20, 20);
        moveHistoryArea.setEditable(false);
        moveHistoryArea.setFont(new Font("Monospaced", Font.PLAIN, 14));

        JScrollPane scrollPane = new JScrollPane(moveHistoryArea);
        scrollPane.setPreferredSize(new Dimension(250, 600));

        add(scrollPane, BorderLayout.EAST);
        refreshBoard(board);
        setSize(800, 800);   // force full window size
        setLocationRelativeTo(null);  // center screen
        //  Create Timer
        timer = new Timer(1000, e -> {
        if (gameOver) {
            timer.stop();
            return;
        }
        if (currentTurn.equals("white")) {
            whiteTime--;
        } else {
            blackTime--;
        }
        // Update Labels
        whiteTimerLabel.setText("White: " + formatTime(whiteTime));
        blackTimerLabel.setText("Black: " + formatTime(blackTime));
        // If time runs out
        if (whiteTime == 0) {
            JOptionPane.showMessageDialog(this, "White's time is up! Black wins!");
            gameOver = true;
            timer.stop();
        }
        if (blackTime == 0) {
            JOptionPane.showMessageDialog(this, "Black's time is up! White wins!");
            gameOver = true;
            timer.stop();
        }
        });
        timer.start();
        setVisible(true);
    }
    
    private void handleClick(int row, int col, Board board) {
        resetBoardColors();
        if (gameOver) return;
        // If no piece selected yet
        if (selectedRow == -1) {

            Piece piece = board.getPiece(row, col);
            if (piece != null && piece.getColor().equals(currentTurn)) {
                selectedRow = row;
                selectedCol = col;
                
                // WRITE IT RIGHT HERE
                squares[row][col].setBackground(Color.YELLOW);
                highlightPossibleMoves(row, col);
            }
        }
        else {

            Piece selectedPiece = board.getPiece(selectedRow, selectedCol);
            if (selectedPiece != null && selectedPiece.isValidMove(row, col, board.getBoard())) {
                Piece capturedPiece = board.getPiece(row, col);
                // Move piece
                board.movePiece(selectedRow, selectedCol, row, col);
                lastFromRow = selectedRow;
                lastFromCol = selectedCol;
                lastToRow = row;
                lastToCol = col;
                // Check if own king is in check
                if (board.isKingInCheck(selectedPiece.getColor())) {

                // Undo move
                    board.movePiece(row, col, selectedRow, selectedCol);
                    board.getBoard()[row][col] = capturedPiece;

                    JOptionPane.showMessageDialog(this, "Illegal move! King would be in check.");
                }
                else {
                    String player = currentTurn.equals("white") ? "White" : "Black";
                    moveHistoryArea.append(selectedPiece.getClass().getSimpleName() +
                " from (" + selectedRow + "," + selectedCol + 
                ") to (" + row + "," + col + ")\n"
                );
                    // Valid move → switch turn
                    currentTurn = currentTurn.equals("white") ? "black" : "white";
                    // 🔥 CHECK / CHECKMATE LOGIC HERE
                    if (board.isKingInCheck(currentTurn)) {
                        if (!board.hasAnyLegalMoves(currentTurn)) {
                            int choice = JOptionPane.showConfirmDialog(
                            this, "CHECKMATE! " + (currentTurn.equals("white") ? "Black" : "White") + " wins! Play again?", "Game Over", JOptionPane.YES_NO_OPTION
                            );
                            gameOver = true; 
                            
                            if (choice == JOptionPane.YES_OPTION) {
                                board = new Board();
                                selectedRow = -1;
                                selectedCol = -1;
                                currentTurn = "white";
                                refreshBoard(board);
                            }                           
                        }
                        else {
                            JOptionPane.showMessageDialog(this, "CHECK!");
                        }
                    }
                    // STALEMATE CHECK (PUT IT HERE)
                    else if (!board.isKingInCheck(currentTurn) && !board.hasAnyLegalMoves(currentTurn)) {
                        JOptionPane.showMessageDialog(this, "STALEMATE! It's a draw.");
                        //System.exit(0);
                        gameOver = true;
                    }
                }
                refreshBoard(board);                                
            }
            selectedRow = -1;
            selectedCol = -1;
            refreshBoard(board);
        }
    }
    
    private void resetBoardColors() {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                if ((r + c) % 2 == 0) {
                    squares[r][c].setBackground(Color.WHITE);
                } else {
                    squares[r][c].setBackground(Color.GRAY);
                }
            }
        }
    }
    private void highlightPossibleMoves(int row, int col) {
        Piece selectedPiece = board.getPiece(row, col);
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {               
                if(selectedPiece != null && selectedPiece.isValidMove(r, c, board.getBoard())) {
                    Board tempBoard = new Board(board);
                    tempBoard.movePiece(row, col, r, c);
                    if (!tempBoard.isKingInCheck(currentTurn)) {
                        squares[r][c].setBackground(Color.GREEN);
                    }
                }
            }
        }
    }    
    private void refreshBoard(Board board) {        
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                // Reset default board colors
                if ((row + col) % 2 == 0) {
                    squares[row][col].setBackground(Color.WHITE);
                } else {
                    squares[row][col].setBackground(Color.GRAY);
                }                
                Piece piece = board.getPiece(row, col);
                if (piece != null) {
                    squares[row][col].setText(getSymbol(piece));
                }
                else {
                    squares[row][col].setText("");
                }                
                 // 🔥 Highlight last move
                if (row == lastFromRow && col == lastFromCol) {
                    squares[row][col].setBackground(new Color(173, 216, 230)); // light blue
                }
                if (row == lastToRow && col == lastToCol) {
                    squares[row][col].setBackground(new Color(0, 102, 204)); // dark blue
                }
            }
        }
    }
    private String formatTime(int seconds) {
        int minutes = seconds / 60;
        int secs = seconds % 60;
        return String.format("%02d:%02d", minutes, secs);
    }
    private String getSymbol(Piece piece) {
        if (piece instanceof King)
            return piece.getColor().equals("white") ? "♔" : "♚";

        if (piece instanceof Queen)
            return piece.getColor().equals("white") ? "♕" : "♛";

        if (piece instanceof Rook)
            return piece.getColor().equals("white") ? "♖" : "♜";

        if (piece instanceof Bishop)
            return piece.getColor().equals("white") ? "♗" : "♝";

        if (piece instanceof Knight)
            return piece.getColor().equals("white") ? "♘" : "♞";

        if (piece instanceof Pawn)
            return piece.getColor().equals("white") ? "♙" : "♟";

        return "";
    }    
}

