package chess;

import chess.pieces.*;

public class Board {

    private Piece[][] grid; // 8x8 array, like a 2D grid

    public Board() {
        grid = new Piece[8][8];
        setupPieces();
    }

    private void setupPieces() {
        // --- BLACK PIECES (top, row 0 and 1) ---
        grid[0][0] = new Rook(false, 0, 0);
        grid[0][1] = new Knight(false, 0, 1);
        grid[0][2] = new Bishop(false, 0, 2);
        grid[0][3] = new Queen(false, 0, 3);
        grid[0][4] = new King(false, 0, 4);
        grid[0][5] = new Bishop(false, 0, 5);
        grid[0][6] = new Knight(false, 0, 6);
        grid[0][7] = new Rook(false, 0, 7);

        for (int col = 0; col < 8; col++) {
            grid[1][col] = new Pawn(false, 1, col);
        }

        // --- WHITE PIECES (bottom, row 6 and 7) ---
        grid[7][0] = new Rook(true, 7, 0);
        grid[7][1] = new Knight(true, 7, 1);
        grid[7][2] = new Bishop(true, 7, 2);
        grid[7][3] = new Queen(true, 7, 3);
        grid[7][4] = new King(true, 7, 4);
        grid[7][5] = new Bishop(true, 7, 5);
        grid[7][6] = new Knight(true, 7, 6);
        grid[7][7] = new Rook(true, 7, 7);

        for (int col = 0; col < 8; col++) {
            grid[6][col] = new Pawn(true, 6, col);
        }
    }

    public Piece getPiece(int row, int col) {
        return grid[row][col];
    }

    public void setPiece(int row, int col, Piece piece) {
        grid[row][col] = piece;
    }

    public Piece[][] getGrid() {
        return grid;
    }
    public void reset() {
        grid = new Piece[8][8];
        setupPieces();
    }
}