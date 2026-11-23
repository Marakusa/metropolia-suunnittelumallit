package Mediator;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.util.List;

/** The window for one chat client. Only builds the UI and forwards user actions to its controller. */
public class ChatWindow implements ChatView {
    private final TextArea messages = new TextArea();
    private final ComboBox<String> recipientBox = new ComboBox<>();
    private final TextField input = new TextField();
    private final Stage stage = new Stage();

    public ChatWindow(ChatClientController controller) {
        messages.setEditable(false);
        messages.setWrapText(true);

        recipientBox.setPromptText("Recipient");
        input.setPromptText("Type a message...");
        HBox.setHgrow(input, Priority.ALWAYS);

        Button sendButton = new Button("Send");
        sendButton.setDefaultButton(true); // Enter in the text field sends too
        sendButton.setOnAction(e -> controller.send(recipientBox.getValue(), input.getText()));

        HBox recipientRow = new HBox(8, new Label("To:"), recipientBox);
        HBox inputRow = new HBox(8, input, sendButton);
        VBox bottom = new VBox(8, recipientRow, inputRow);
        bottom.setPadding(new Insets(8, 0, 0, 0));

        BorderPane root = new BorderPane(messages);
        root.setBottom(bottom);
        root.setPadding(new Insets(10));

        stage.setTitle("Chat - " + controller.getUsername());
        stage.setScene(new Scene(root, 360, 420));
        stage.setOnCloseRequest(e -> controller.disconnect());
    }

    public void show(double x, double y) {
        stage.setX(x);
        stage.setY(y);
        stage.show();
    }

    @Override
    public void showMessage(String text) {
        messages.appendText(text + "\n");
    }

    @Override
    public void setRecipients(List<String> recipients) {
        String selected = recipientBox.getValue();
        recipientBox.getItems().setAll(recipients);
        if (recipients.contains(selected)) {
            recipientBox.setValue(selected);
        } else if (!recipients.isEmpty()) {
            recipientBox.setValue(recipients.get(0));
        } else {
            recipientBox.setValue(null);
        }
    }

    @Override
    public void clearInput() {
        input.clear();
        input.requestFocus();
    }
}
