package Command;

import java.util.EnumMap;
import java.util.Map;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.input.KeyCode;
import javafx.scene.input.KeyEvent;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Rectangle;
import javafx.stage.Stage;

/**
 * Client and invoker: wires keys and the button to command objects. The GUI
 * never changes the grid directly; it only calls execute() on a command.
 */
public class PixelArtEditor extends Application {
    private static final int CELL_SIZE = 40;

    private final PixelGrid grid = new PixelGrid();
    private final Rectangle[][] cells = new Rectangle[PixelGrid.SIZE][PixelGrid.SIZE];

    @Override
    public void start(Stage stage) {
        Map<KeyCode, Command> keyBindings = new EnumMap<>(KeyCode.class);
        keyBindings.put(KeyCode.UP, new MoveCursorUpCommand(grid));
        keyBindings.put(KeyCode.DOWN, new MoveCursorDownCommand(grid));
        keyBindings.put(KeyCode.LEFT, new MoveCursorLeftCommand(grid));
        keyBindings.put(KeyCode.RIGHT, new MoveCursorRightCommand(grid));
        keyBindings.put(KeyCode.SPACE, new TogglePixelCommand(grid));
        Command generateCode = new GenerateCodeCommand(grid);

        GridPane gridPane = new GridPane();
        gridPane.setHgap(2);
        gridPane.setVgap(2);
        for (int row = 0; row < PixelGrid.SIZE; row++) {
            for (int col = 0; col < PixelGrid.SIZE; col++) {
                Rectangle cell = new Rectangle(CELL_SIZE, CELL_SIZE);
                cells[row][col] = cell;
                gridPane.add(cell, col, row);
            }
        }

        Button codeButton = new Button("Create Code");
        codeButton.setFocusTraversable(false);
        codeButton.setOnAction(e -> generateCode.execute());

        Label help = new Label("Arrow keys: move cursor   Space: toggle pixel");

        VBox root = new VBox(12, gridPane, help, codeButton);
        root.setAlignment(Pos.CENTER);
        root.setPadding(new Insets(16));

        Scene scene = new Scene(root);
        // A filter catches the keys before any control can use them
        // (e.g. arrows moving focus or space pressing the button).
        scene.addEventFilter(KeyEvent.KEY_PRESSED, event -> {
            Command command = keyBindings.get(event.getCode());
            if (command != null) {
                command.execute();
                event.consume();
            }
        });

        grid.setOnChange(this::render);
        render();

        stage.setTitle("Pixel Art Editor");
        stage.setScene(scene);
        stage.setResizable(false);
        stage.show();
    }

    private void render() {
        for (int row = 0; row < PixelGrid.SIZE; row++) {
            for (int col = 0; col < PixelGrid.SIZE; col++) {
                Rectangle cell = cells[row][col];
                cell.setFill(grid.isOn(row, col) ? Color.BLACK : Color.WHITE);
                boolean isCursor = row == grid.getCursorRow() && col == grid.getCursorCol();
                cell.setStroke(isCursor ? Color.RED : Color.LIGHTGRAY);
                cell.setStrokeWidth(isCursor ? 3 : 1);
            }
        }
    }
}
