package chess;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        Board board = new Board();
        GameController controller = new GameController(board);
        BoardView boardView = new BoardView(board, controller);

        Scene scene = new Scene(boardView, 640, 680);

        stage.setTitle("Chess Game");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }


}