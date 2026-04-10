/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package chessgame;

/**
 *
 * @author Valencia
 */
public class Board {
    Piece[][] board;

    public Board() {
        board = new Piece[8][8];
        initializeBoard();
    }

    private void initializeBoard() {
        // We will add pieces later
         // Pawns
        for (int i = 0; i < 8; i++) {
            board[1][i] = new Pawn("black", 1, i);
            board[6][i] = new Pawn("white", 6, i);
        }

        // Rooks
        board[0][0] = new Rook("black", 0, 0);
        board[0][7] = new Rook("black", 0, 7);
        board[7][0] = new Rook("white", 7, 0);
        board[7][7] = new Rook("white", 7, 7);

        // Knights
        board[0][1] = new Knight("black", 0, 1);
        board[0][6] = new Knight("black", 0, 6);
        board[7][1] = new Knight("white", 7, 1);
        board[7][6] = new Knight("white", 7, 6);

        // Bishops
        board[0][2] = new Bishop("black", 0, 2);
        board[0][5] = new Bishop("black", 0, 5);
        board[7][2] = new Bishop("white", 7, 2);
        board[7][5] = new Bishop("white", 7, 5);

        // Queens
        board[0][3] = new Queen("black", 0, 3);
        board[7][3] = new Queen("white", 7, 3);

        // Kings
        board[0][4] = new King("black", 0, 4);
        board[7][4] = new King("white", 7, 4);
    } 
     // 4️⃣ Getter method (VERY IMPORTANT)
    public Piece getPiece(int row, int col) {
        return board[row][col];
    }
    public boolean movePiece(int fromRow, int fromCol, int toRow, int toCol) {
        
        Piece movingPiece = board[fromRow][fromCol];
        if (movingPiece == null) {
            return false;
        }
    // Cannot move to same square
        if (fromRow == toRow && fromCol == toCol) {
            return false;
        }
    // Outside board safety
        if (toRow < 0 || toRow >= 8 || toCol < 0 || toCol >= 8) {
            return false;
        }
        Piece target = board[toRow][toCol];
    // Cannot capture own piece
        if (target != null && target.getColor().equals(movingPiece.getColor())) {
            return false;
        }
    // Validate piece movement
        if (!movingPiece.isValidMove(toRow, toCol, board)) {
            return false;
        }
    // 🔥 TEMPORARY MOVE (to check self-check)
        board[toRow][toCol] = movingPiece;
        board[fromRow][fromCol] = null;
        int oldRow = movingPiece.getRow();
        int oldCol = movingPiece.getCol();
        movingPiece.setRow(toRow);
        movingPiece.setCol(toCol);
    // ❌ If move leaves king in check → undo
        if (isKingInCheck(movingPiece.getColor())) {
            board[fromRow][fromCol] = movingPiece;
            board[toRow][toCol] = target;
            movingPiece.setRow(oldRow);
            movingPiece.setCol(oldCol);
            return false;
        }
    // ✅ Pawn promotion
        if (movingPiece instanceof Pawn) {
            if ((movingPiece.getColor().equals("white") && toRow == 0) ||
             (movingPiece.getColor().equals("black") && toRow == 7)) {
                board[toRow][toCol] = new Queen(movingPiece.getColor(), toRow, toCol);
            }
        }
        return true;
    }
    public Board(Board other) {
        this.board = new Piece[8][8];
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece piece = other.board[r][c];
                if (piece != null) {    
                    if (piece instanceof Pawn)
                        this.board[r][c] = new Pawn(piece.getColor(), r, c);
                    else if (piece instanceof Rook)
                        this.board[r][c] = new Rook(piece.getColor(), r, c);
                    else if (piece instanceof Knight)
                        this.board[r][c] = new Knight(piece.getColor(), r, c);
                    else if (piece instanceof Bishop)   
                        this.board[r][c] = new Bishop(piece.getColor(), r, c);  
                    else if (piece instanceof Queen)
                        this.board[r][c] = new Queen(piece.getColor(), r, c);
                    else if (piece instanceof King)
                        this.board[r][c] = new King(piece.getColor(), r, c);
                }
            }
        }
    }
    public boolean isKingInCheck(String color) {
        int kingRow = -1;
        int kingCol = -1;

        // 1. Find King
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];

                //if (piece instanceof King && piece.getColor().equals(color)) {
                if (piece != null && piece instanceof King && piece.getColor().equals(color)) {
                    kingRow = row;
                    kingCol = col;
                    break;
                }
            }
        }   

        // 2. Check if any opponent piece can attack king
        for (int row = 0; row < 8; row++) {
            for (int col = 0; col < 8; col++) {
                Piece piece = board[row][col];
                if (piece != null && !piece.getColor().equals(color)) {
                    if (piece.isValidMove(kingRow, kingCol, board)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public boolean hasAnyLegalMoves(String color) {

    for (int fromRow = 0; fromRow < 8; fromRow++) {
        for (int fromCol = 0; fromCol < 8; fromCol++) {

            Piece piece = board[fromRow][fromCol];

            if (piece != null && piece.getColor().equals(color)) {

                for (int toRow = 0; toRow < 8; toRow++) {
                    for (int toCol = 0; toCol < 8; toCol++) {

                        if (piece.isValidMove(toRow, toCol, board)) {

                            // 🔥 USE TEMP BOARD (THIS IS THE FIX)
                            Board tempBoard = new Board(this);
                            if(tempBoard.movePiece(fromRow, fromCol, toRow, toCol)){
                              if(!tempBoard.isKingInCheck(color)){
                                return true;
                              }
                            }                           
                        }
                    }
                }
            }
        }
    }

    return false;
}

    public Piece[][] getBoard() {
        return board;
    }
}
