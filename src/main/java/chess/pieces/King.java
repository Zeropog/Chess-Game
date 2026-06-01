package chess.pieces;

import chess.Piece;
import chess.PieceType;

public class King extends Piece {

    public King(boolean isWhite, int row, int col) {
        super(PieceType.KING, isWhite, row, col);
    }

    @Override
    public boolean canMoveTo(int targetRow, int targetCol, Piece[][] board) {
        if (targetRow < 0 || targetRow > 7 || targetCol < 0 || targetCol > 7) return false;
        if (targetRow == row && targetCol == col) return false;
        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // King moves one square in any direction
        if (rowDiff > 1 || colDiff > 1) return false;

        Piece target = board[targetRow][targetCol];
        return target == null || target.isWhite() != isWhite;
    }
}