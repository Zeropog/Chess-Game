package chess.pieces;

import chess.Piece;
import chess.PieceType;

public class Rook extends Piece {

    public Rook(boolean isWhite, int row, int col) {
        super(PieceType.ROOK, isWhite, row, col);
    }

    @Override
    public boolean canMoveTo(int targetRow, int targetCol, Piece[][] board) {
        // Boundary check
        if (targetRow < 0 || targetRow > 7 || targetCol < 0 || targetCol > 7) return false;

        // Must move in straight line
        if (targetRow != row && targetCol != col) return false;

        // Can't stay in same square
        if (targetRow == row && targetCol == col) return false;

        // Check horizontal path
        if (targetRow == row) {
            int step = targetCol > col ? 1 : -1;
            for (int c = col + step; c != targetCol; c += step) {
                if (board[row][c] != null) return false;
            }
        }

        // Check vertical path
        if (targetCol == col) {
            int step = targetRow > row ? 1 : -1;
            for (int r = row + step; r != targetRow; r += step) {
                if (board[r][col] != null) return false;
            }
        }

        Piece target = board[targetRow][targetCol];
        return target == null || target.isWhite() != isWhite;
    }
}