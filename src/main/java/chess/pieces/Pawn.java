package chess.pieces;

import chess.Piece;
import chess.PieceType;

public class Pawn extends Piece {

    public Pawn(boolean isWhite, int row, int col) {
        super(PieceType.PAWN, isWhite, row, col);
    }

    @Override
    public boolean canMoveTo(int targetRow, int targetCol, Piece[][] board) {
        if (targetRow < 0 || targetRow > 7 || targetCol < 0 || targetCol > 7) return false;
        int direction = isWhite ? -1 : 1; // white moves up, black moves down
        int startRow = isWhite ? 6 : 1;

        // Move forward one square
        if (targetCol == col && targetRow == row + direction && board[targetRow][targetCol] == null) {
            return true;
        }
        // Move forward two squares from starting position
        if (targetCol == col && row == startRow && targetRow == row + 2 * direction
                && board[targetRow][targetCol] == null
                && board[row + direction][col] == null) {
            return true;
        }
        // Diagonal capture
        if (Math.abs(targetCol - col) == 1 && targetRow == row + direction
                && board[targetRow][targetCol] != null
                && board[targetRow][targetCol].isWhite() != isWhite) {
            return true;
        }
        return false;
    }
}