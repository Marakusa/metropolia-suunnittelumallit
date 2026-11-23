package Mediator;

import java.util.ArrayList;
import java.util.List;

/**
 * One controller per chat client. The view calls {@link #send}, the mediator calls
 * {@link #receiveMessage}; the controller never talks to other clients directly.
 */
public class ChatClientController {
    private final String username;
    private final ChatMediator mediator;
    private ChatView view;

    public ChatClientController(String username, ChatMediator mediator) {
        this.username = username;
        this.mediator = mediator;
    }

    public String getUsername() {
        return username;
    }

    /** Attaches the window and joins the chat. */
    public void connect(ChatView view) {
        this.view = view;
        mediator.register(this);
    }

    public void disconnect() {
        mediator.unregister(this);
    }

    /** Called by the view when the user presses Send. */
    public void send(String recipient, String message) {
        if (recipient == null || recipient.isBlank()) {
            view.showMessage("[System] Choose a recipient first.");
            return;
        }
        if (message == null || message.isBlank()) {
            return;
        }
        String text = message.trim();
        if (mediator.sendMessage(username, recipient, text)) {
            String target = ChatMediator.EVERYONE.equals(recipient) ? "everyone" : recipient;
            view.showMessage("To " + target + ": " + text);
            view.clearInput();
        } else {
            view.showMessage("[System] " + recipient + " is not online.");
        }
    }

    /** Called by the mediator. */
    public void receiveMessage(String sender, String message, boolean toEveryone) {
        view.showMessage("From " + sender + (toEveryone ? " (to everyone)" : "") + ": " + message);
    }

    /** Called by the mediator. */
    public void receiveSystemMessage(String text) {
        view.showMessage("[System] " + text);
    }

    /** Called by the mediator whenever someone joins or leaves. */
    public void updateRecipients(List<String> otherUsers) {
        List<String> recipients = new ArrayList<>(otherUsers);
        if (otherUsers.size() > 1) {
            recipients.add(ChatMediator.EVERYONE);
        }
        view.setRecipients(recipients);
    }
}
