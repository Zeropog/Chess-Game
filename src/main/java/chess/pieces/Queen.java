package chess.pieces;

import chess.Piece;
import chess.PieceType;

public class Queen extends Piece {

    public Queen(boolean isWhite, int row, int col) {
        super(PieceType.QUEEN, isWhite, row, col);
    }

    @Override
    public boolean canMoveTo(int targetRow, int targetCol, Piece[][] board) {
        if (targetRow < 0 || targetRow > 7 || targetCol < 0 || targetCol > 7) return false;
        // Queen = Rook + Bishop combined
        Rook rook = new Rook(isWhite, row, col);
        Bishop bishop = new Bishop(isWhite, row, col);
        return rook.canMoveTo(targetRow, targetCol, board) ||
                bishop.canMoveTo(targetRow, targetCol, board);
    }
}