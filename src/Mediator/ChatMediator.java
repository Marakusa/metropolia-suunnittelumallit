package Mediator;

/**
 * The mediator: the only thing chat clients talk to. Clients never hold
 * references to each other.
 */
public interface ChatMediator {
    String EVERYONE = "Everyone";

    void register(ChatClientController client);

    void unregister(ChatClientController client);

    /**
     * Delivers a message to one user, or to all other users when recipient is {@link #EVERYONE}.
     *
     * @return false if the recipient isn't connected
     */
    boolean sendMessage(String sender, String recipient, String message);
}
