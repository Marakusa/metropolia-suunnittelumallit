package Mediator;

import javafx.application.Application;
import javafx.stage.Stage;

/** Opens one chat window per user, all connected to the same mediator. */
public class ChatApp extends Application {
    private static final String[] USERNAMES = {"Alice", "Bob", "Charlie"};

    @Override
    public void start(Stage primaryStage) {
        ChatMediator server = new ChatServer();

        for (int i = 0; i < USERNAMES.length; i++) {
            ChatClientController controller = new ChatClientController(USERNAMES[i], server);
            ChatWindow window = new ChatWindow(controller);
            controller.connect(window);
            window.show(40 + i * 380, 100);
        }
    }
}
