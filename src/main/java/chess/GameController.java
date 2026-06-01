package chess;

import chess.pieces.Pawn;
import chess.pieces.Queen;

public class GameController {

    private Board board;
    private Piece selectedPiece;
    private int selectedRow = -1;
    private int selectedCol = -1;
    private boolean whiteTurn = true;

    public GameController(Board board) {
        this.board = board;
    }

    public boolean handleClick(int row, int col) {
        Piece clickedPiece = board.getPiece(row, col);

        // Case 1: No piece selected yet
        if (selectedPiece == null) {
            if (clickedPiece != null && clickedPiece.isWhite() == whiteTurn) {
                selectedPiece = clickedPiece;
                selectedRow = row;
                selectedCol = col;
            }
            return false;
        }

        // Case 2: Clicked same piece — deselect
        if (selectedRow == row && selectedCol == col) {
            clearSelection();
            return false;
        }

        // Case 3: Clicked another own piece — switch selection
        if (clickedPiece != null && clickedPiece.isWhite() == whiteTurn) {
            selectedPiece = clickedPiece;
            selectedRow = row;
            selectedCol = col;
            return false;
        }

        // Case 4: Try castling if King moves 2 squares sideways
        if (selectedPiece.getType() == PieceType.KING && Math.abs(col - selectedCol) == 2) {
            if (tryCastle(selectedRow, selectedCol, row, col)) {
                return true;
            }
            clearSelection();
            return false;
        }

        // Case 5: Try normal move
        if (selectedPiece.canMoveTo(row, col, board.getGrid())) {
            if (!moveLeavesKingInCheck(selectedRow, selectedCol, row, col)) {
                movePiece(row, col);
                return true;
            }
            clearSelection();
            return false;
        }

        clearSelection();
        return false;
    }
    private void clearSelection() {
        selectedPiece = null;
        selectedRow = -1;
        selectedCol = -1;
    }

    private void movePiece(int targetRow, int targetCol) {
        board.setPiece(targetRow, targetCol, selectedPiece);
        board.setPiece(selectedRow, selectedCol, null);
        selectedPiece.setRow(targetRow);
        selectedPiece.setCol(targetCol);
        selectedPiece.setHasMoved(true);

        checkPawnPromotion(targetRow, targetCol);

        whiteTurn = !whiteTurn;
        clearSelection();
    }

    private void checkPawnPromotion(int row, int col) {
        Piece piece = board.getPiece(row, col);
        if (piece instanceof Pawn) {
            if ((piece.isWhite() && row == 0) || (!piece.isWhite() && row == 7)) {
                board.setPiece(row, col, new Queen(piece.isWhite(), row, col));
            }
        }
    }

    public boolean tryCastle(int fromRow, int fromCol, int toRow, int toCol) {
        Piece king = board.getPiece(fromRow, fromCol);

        // Must be a King that hasn't moved
        if (king == null || king.getType() != PieceType.KING || king.hasMoved()) return false;

        // Must be same row, exactly 2 squares sideways
        if (fromRow != toRow || Math.abs(toCol - fromCol) != 2) return false;

        // King must not be in check
        if (isCurrentPlayerInCheck()) return false;

        boolean kingSide = toCol > fromCol;
        int rookCol = kingSide ? 7 : 0;
        int rookTargetCol = kingSide ? fromCol + 1 : fromCol - 1;
        int direction = kingSide ? 1 : -1;

        Piece rook = board.getPiece(fromRow, rookCol);

        // Rook must exist and not have moved
        if (rook == null || rook.getType() != PieceType.ROOK || rook.hasMoved()) return false;

        // No pieces between King and Rook
        int start = Math.min(fromCol, rookCol) + 1;
        int end = Math.max(fromCol, rookCol);
        for (int c = start; c < end; c++) {
            if (board.getPiece(fromRow, c) != null) return false;
        }

        // King must not pass through attacked square
        int passThroughCol = fromCol + direction;
        if (isKingUnderAttack(fromRow, passThroughCol, king.isWhite(), board.getGrid())) return false;

        // King must not land on attacked square
        if (isKingUnderAttack(fromRow, toCol, king.isWhite(), board.getGrid())) return false;

        // Perform castling — move King
        board.setPiece(fromRow, toCol, king);
        board.setPiece(fromRow, fromCol, null);
        king.setRow(fromRow);
        king.setCol(toCol);
        king.setHasMoved(true);

        // Move Rook
        board.setPiece(fromRow, rookTargetCol, rook);
        board.setPiece(fromRow, rookCol, null);
        rook.setRow(fromRow);
        rook.setCol(rookTargetCol);
        rook.setHasMoved(true);

        whiteTurn = !whiteTurn;
        clearSelection();
        return true;
    }

    public boolean moveLeavesKingInCheck(int fromRow, int fromCol, int toRow, int toCol) {
        Piece[][] tempGrid = copyGrid(board.getGrid());

        tempGrid[toRow][toCol] = tempGrid[fromRow][fromCol];
        tempGrid[fromRow][fromCol] = null;

        boolean isWhite = tempGrid[toRow][toCol].isWhite();
        int kingRow = -1, kingCol = -1;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = tempGrid[r][c];
                if (p != null && p.getType() == PieceType.KING && p.isWhite() == isWhite) {
                    kingRow = r;
                    kingCol = c;
                }
            }
        }

        return isKingUnderAttack(kingRow, kingCol, isWhite, tempGrid);
    }

    public boolean isKingUnderAttack(int kingRow, int kingCol, boolean isWhite, Piece[][] grid) {
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p != null && p.isWhite() != isWhite) {
                    if (p.canMoveTo(kingRow, kingCol, grid)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    private Piece[][] copyGrid(Piece[][] original) {
        Piece[][] copy = new Piece[8][8];
        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                copy[r][c] = original[r][c];
            }
        }
        return copy;
    }

    public boolean isCurrentPlayerInCheck() {
        Piece[][] grid = board.getGrid();
        int kingRow = -1, kingCol = -1;

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p != null && p.getType() == PieceType.KING && p.isWhite() == whiteTurn) {
                    kingRow = r;
                    kingCol = c;
                }
            }
        }
        return isKingUnderAttack(kingRow, kingCol, whiteTurn, grid);
    }

    public boolean hasAnyValidMove() {
        Piece[][] grid = board.getGrid();

        for (int r = 0; r < 8; r++) {
            for (int c = 0; c < 8; c++) {
                Piece p = grid[r][c];
                if (p != null && p.isWhite() == whiteTurn) {
                    for (int tr = 0; tr < 8; tr++) {
                        for (int tc = 0; tc < 8; tc++) {
                            if (p.canMoveTo(tr, tc, grid)) {
                                if (!moveLeavesKingInCheck(r, c, tr, tc)) {
                                    return true;
                                }
                            }
                        }
                    }
                }
            }
        }
        return false;
    }

    public boolean isCheckmate() {
        return isCurrentPlayerInCheck() && !hasAnyValidMove();
        //return true;
    }

    public boolean isStalemate() {
        return !isCurrentPlayerInCheck() && !hasAnyValidMove();
    }

    public void reset() {
        selectedPiece = null;
        selectedRow = -1;
        selectedCol = -1;
        whiteTurn = true;
    }

    // Getters
    public int getSelectedRow() { return selectedRow; }
    public int getSelectedCol() { return selectedCol; }
    public boolean isWhiteTurn() { return whiteTurn; }
    public Piece getSelectedPiece() { return selectedPiece; }
}