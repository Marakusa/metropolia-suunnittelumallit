package Command;

import javafx.application.Application;

/**
 * Launcher: starting a class that extends Application directly fails when
 * JavaFX is on the classpath instead of the module path.
 */
public class Main {
    public static void main(String[] args) {
        Application.launch(PixelArtEditor.class, args);
    }
}
