package Mediator;

import java.util.List;

/** What a controller needs from its window. Keeps the controller free of JavaFX code. */
public interface ChatView {
    void showMessage(String text);

    void setRecipients(List<String> recipients);

    void clearInput();
}
