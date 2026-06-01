package chess.pieces;

import chess.Piece;
import chess.PieceType;

public class Knight extends Piece {

    public Knight(boolean isWhite, int row, int col) {
        super(PieceType.KNIGHT, isWhite, row, col);
    }

    @Override
    public boolean canMoveTo(int targetRow, int targetCol, Piece[][] board) {
        if (targetRow < 0 || targetRow > 7 || targetCol < 0 || targetCol > 7) return false;
        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        // L-shape move
        if (!((rowDiff == 2 && colDiff == 1) || (rowDiff == 1 && colDiff == 2))) return false;

        Piece target = board[targetRow][targetCol];
        return target == null || target.isWhite() != isWhite;
    }
}