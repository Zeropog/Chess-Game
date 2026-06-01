package chess;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.scene.text.Font;
import javafx.scene.text.FontWeight;
import javafx.scene.text.Text;
import javafx.scene.text.TextAlignment;

public class BoardView extends GridPane {

    private static final int TILE_SIZE = 80;
    private static final int BOARD_SIZE = 8;

    private Board board;
    private GameController controller;

    public BoardView(Board board, GameController controller) {
        this.board = board;
        this.controller = controller;
        render();
    }

    public void render() {
        getChildren().clear();

        // Show game over screen if checkmate or stalemate
        if (controller.isCheckmate()) {
            showGameOverScreen(false);
            return;
        }

        if (controller.isStalemate()) {
            showGameOverScreen(true);
            return;
        }

        for (int row = 0; row < BOARD_SIZE; row++) {
            for (int col = 0; col < BOARD_SIZE; col++) {

                final int r = row;
                final int c = col;

                Rectangle tile = new Rectangle(TILE_SIZE, TILE_SIZE);

                // Base tile color
                if ((row + col) % 2 == 0) {
                    tile.setFill(Color.web("#F0D9B5"));
                } else {
                    tile.setFill(Color.web("#B58863"));
                }

                // Highlight selected piece
                if (row == controller.getSelectedRow() && col == controller.getSelectedCol()) {
                    tile.setFill(Color.web("#F6F669"));
                }

                // Highlight King in check with red
                Piece p = board.getPiece(row, col);
                if (p != null && p.getType() == PieceType.KING
                        && p.isWhite() == controller.isWhiteTurn()
                        && controller.isCurrentPlayerInCheck()) {
                    tile.setFill(Color.web("#FF4444"));
                }

                StackPane cell = new StackPane();
                cell.getChildren().add(tile);

                if (p != null) {
                    Text symbol = new Text(p.getSymbol());
                    symbol.setFont(Font.font(48));
                    cell.getChildren().add(symbol);
                }

                cell.setOnMouseClicked(e -> {
                    controller.handleClick(r, c);
                    render();
                });

                add(cell, col, row);
            }
        }

        // Turn indicator at the bottom
        addTurnIndicator();
    }

    private void addTurnIndicator() {
        String turn = controller.isWhiteTurn() ? "⬜ White's Turn" : "⬛ Black's Turn";
        String check = controller.isCurrentPlayerInCheck() ? "  ⚠️ CHECK!" : "";

        Text indicator = new Text(turn + check);
        indicator.setFont(Font.font("Arial", FontWeight.BOLD, 18));
        indicator.setFill(Color.web("#333333"));

        StackPane bar = new StackPane(indicator);
        bar.setPrefSize(640, 40);
        bar.setStyle("-fx-background-color: #eeeeee;");

        add(bar, 0, 8, 8, 1); // span all 8 columns, row 8
    }

    private void showGameOverScreen(boolean isStalemate) {
        // Dark overlay background
        StackPane overlay = new StackPane();
        overlay.setPrefSize(640, 640);
        overlay.setStyle("-fx-background-color: rgba(0,0,0,0.85);");

        VBox content = new VBox(20);
        content.setAlignment(Pos.CENTER);
        content.setPadding(new Insets(40));

        // Title
        Text title = new Text(isStalemate ? "🤝 Stalemate!" : "🏆 Checkmate!");
        title.setFont(Font.font("Arial", FontWeight.BOLD, 48));
        title.setFill(Color.WHITE);
        title.setTextAlignment(TextAlignment.CENTER);

        // Subtitle
        String subtitle = isStalemate
                ? "It's a draw!"
                : (controller.isWhiteTurn() ? "Black Wins! ♛" : "White Wins! ♕");

        Text result = new Text(subtitle);
        result.setFont(Font.font("Arial", FontWeight.BOLD, 28));
        result.setFill(Color.web("#FFD700")); // gold color
        result.setTextAlignment(TextAlignment.CENTER);

        // Restart button
        Button restartBtn = new Button("🔄 Play Again");
        restartBtn.setFont(Font.font("Arial", FontWeight.BOLD, 20));
        restartBtn.setStyle(
                "-fx-background-color: #4CAF50;" +
                        "-fx-text-fill: white;" +
                        "-fx-padding: 12 30 12 30;" +
                        "-fx-background-radius: 8;" +
                        "-fx-cursor: hand;"
        );

        restartBtn.setOnMouseClicked(e -> restartGame());

        content.getChildren().addAll(title, result, restartBtn);
        overlay.getChildren().add(content);

        add(overlay, 0, 0, 8, 8); // span entire board
    }

    private void restartGame() {
        // Reset board and controller
        board.reset();
        controller.reset();
        render();
    }
}