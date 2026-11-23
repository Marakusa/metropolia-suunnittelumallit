package Mediator;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Concrete mediator: keeps track of connected clients and routes messages between them. */
public class ChatServer implements ChatMediator {
    private final Map<String, ChatClientController> clients = new LinkedHashMap<>();

    @Override
    public void register(ChatClientController client) {
        if (clients.containsKey(client.getUsername()) || EVERYONE.equals(client.getUsername())) {
            throw new IllegalArgumentException("Username already taken: " + client.getUsername());
        }
        clients.put(client.getUsername(), client);
        broadcastSystemMessage(client.getUsername() + " joined the chat.");
        notifyUserListChanged();
    }

    @Override
    public void unregister(ChatClientController client) {
        if (clients.remove(client.getUsername()) != null) {
            broadcastSystemMessage(client.getUsername() + " left the chat.");
            notifyUserListChanged();
        }
    }

    @Override
    public boolean sendMessage(String sender, String recipient, String message) {
        if (EVERYONE.equals(recipient)) {
            for (ChatClientController client : clients.values()) {
                if (!client.getUsername().equals(sender)) {
                    client.receiveMessage(sender, message, true);
                }
            }
            return true;
        }

        ChatClientController target = clients.get(recipient);
        if (target == null) {
            return false;
        }
        target.receiveMessage(sender, message, false);
        return true;
    }

    private void broadcastSystemMessage(String text) {
        for (ChatClientController client : clients.values()) {
            client.receiveSystemMessage(text);
        }
    }

    /** Each client gets the list of everyone else, so its recipient picker stays up to date. */
    private void notifyUserListChanged() {
        for (ChatClientController client : clients.values()) {
            List<String> others = new ArrayList<>();
            for (String name : clients.keySet()) {
                if (!name.equals(client.getUsername())) {
                    others.add(name);
                }
            }
            client.updateRecipients(others);
        }
    }
}
