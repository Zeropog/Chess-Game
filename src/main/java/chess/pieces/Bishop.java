package chess.pieces;

import chess.Piece;
import chess.PieceType;

public class Bishop extends Piece {

    public Bishop(boolean isWhite, int row, int col) {
        super(PieceType.BISHOP, isWhite, row, col);
    }

    @Override
    public boolean canMoveTo(int targetRow, int targetCol, Piece[][] board) {
        if (targetRow < 0 || targetRow > 7 || targetCol < 0 || targetCol > 7) return false;
        if (targetRow == row && targetCol == col) return false;
        int rowDiff = Math.abs(targetRow - row);
        int colDiff = Math.abs(targetCol - col);

        if (rowDiff != colDiff) return false;

        int rowStep = targetRow > row ? 1 : -1;
        int colStep = targetCol > col ? 1 : -1;

        int r = row + rowStep, c = col + colStep;
        while (r != targetRow) {
            if (board[r][c] != null) return false;
            r += rowStep;
            c += colStep;
        }
        Piece target = board[targetRow][targetCol];
        return target == null || target.isWhite() != isWhite;
    }
}