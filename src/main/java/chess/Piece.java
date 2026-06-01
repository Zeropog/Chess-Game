package chess;

public abstract class Piece {

    protected PieceType type;
    protected boolean isWhite;
    protected int row;
    protected int col;

    public Piece(PieceType type, boolean isWhite, int row, int col) {
        this.type = type;
        this.isWhite = isWhite;
        this.row = row;
        this.col = col;
    }

    // Every piece MUST implement its own move logic
    public abstract boolean canMoveTo(int targetRow, int targetCol, Piece[][] board);

    // Getters
    public PieceType getType() { return type; }
    public boolean isWhite() { return isWhite; }
    public int getRow() { return row; }
    public int getCol() { return col; }
    public void setRow(int row) { this.row = row; }
    public void setCol(int col) { this.col = col; }

    // Returns the chess symbol for each piece
    public String getSymbol() {
        return switch (type) {
            case KING   -> isWhite ? "♔" : "♚";
            case QUEEN  -> isWhite ? "♕" : "♛";
            case ROOK   -> isWhite ? "♖" : "♜";
            case BISHOP -> isWhite ? "♗" : "♝";
            case KNIGHT -> isWhite ? "♘" : "♞";
            case PAWN   -> isWhite ? "♙" : "♟";
        };
    }

    protected boolean hasMoved = false;

    public boolean hasMoved() { return hasMoved; }
    public void setHasMoved(boolean hasMoved) { this.hasMoved = hasMoved; }
}