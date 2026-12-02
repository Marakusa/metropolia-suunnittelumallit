package Facade;

public class Main {
    public static void main(String[] args) {
        ApiFacade facade = new ApiFacade();

        // The joke from the original JokeClient, now in one call.
        System.out.println("Chuck Norris joke:");
        demo(facade, "https://api.chucknorris.io/jokes/random", "value");

        // A second API: latest foreign exchange rates.
        System.out.println("\nExchange rates:");
        demo(facade, "https://api.fxratesapi.com/latest", "base");
        demo(facade, "https://api.fxratesapi.com/latest", "EUR"); // nested inside "rates"

        // Error handling.
        System.out.println("\nError cases:");
        demo(facade, "not a url", "value");
        demo(facade, "https://api.chucknorris.io/jokes/doesnotexist", "value");
        demo(facade, "https://api.chucknorris.io/jokes/random", "nonexistent");
    }

    private static void demo(ApiFacade facade, String url, String attribute) {
        try {
            System.out.println("  " + attribute + " = " + facade.getAttributeValueFromJson(url, attribute));
        } catch (Exception e) {
            System.out.println("  " + attribute + " -> " + e.getClass().getSimpleName() + ": " + e.getMessage());
        }
    }
}
