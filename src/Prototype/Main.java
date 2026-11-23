package Prototype;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    private static final List<Recommendation> recommendations = new ArrayList<>();
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        addSampleData();

        while (true) {
            System.out.println();
            System.out.println("=== Book Recommendations ===");
            System.out.println("1. View recommendations");
            System.out.println("2. Clone and modify a recommendation");
            System.out.println("3. Create a new recommendation from scratch");
            System.out.println("0. Exit");

            switch (readInt("Choice: ")) {
                case 1 -> listRecommendations();
                case 2 -> cloneRecommendation();
                case 3 -> editAndSave(new Recommendation(readLine("Target audience: ")));
                case 0 -> {
                    System.out.println("Bye!");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static void addSampleData() {
        Recommendation teens = new Recommendation("Teens");
        teens.addBook(new Book("J.R.R. Tolkien", "The Hobbit", "Fantasy", 1937));
        teens.addBook(new Book("Suzanne Collins", "The Hunger Games", "Dystopia", 2008));
        teens.addBook(new Book("Ursula K. Le Guin", "A Wizard of Earthsea", "Fantasy", 1968));
        recommendations.add(teens);

        Recommendation sciFi = new Recommendation("Sci-fi fans");
        sciFi.addBook(new Book("Frank Herbert", "Dune", "Science fiction", 1965));
        sciFi.addBook(new Book("Isaac Asimov", "Foundation", "Science fiction", 1951));
        sciFi.addBook(new Book("Ted Chiang", "Stories of Your Life and Others", "Science fiction", 2002));
        recommendations.add(sciFi);

        Recommendation classics = new Recommendation("Classic literature readers");
        classics.addBook(new Book("Jane Austen", "Pride and Prejudice", "Romance", 1813));
        classics.addBook(new Book("Fyodor Dostoevsky", "Crime and Punishment", "Novel", 1866));
        recommendations.add(classics);
    }

    private static void listRecommendations() {
        if (recommendations.isEmpty()) {
            System.out.println("No recommendations yet.");
            return;
        }
        for (int i = 0; i < recommendations.size(); i++) {
            System.out.println("[" + (i + 1) + "] " + recommendations.get(i));
        }
    }

    private static void cloneRecommendation() {
        listRecommendations();
        if (recommendations.isEmpty()) {
            return;
        }
        int index = readInt("Recommendation to clone: ") - 1;
        if (index < 0 || index >= recommendations.size()) {
            System.out.println("No such recommendation.");
            return;
        }
        // Prototype pattern: start from a deep copy of an existing list.
        Recommendation copy = recommendations.get(index).clone();
        System.out.println("Cloned. Edits below only affect the copy.");
        editAndSave(copy);
    }

    /** Edit a draft recommendation; it's added to the list only if the user saves it. */
    private static void editAndSave(Recommendation draft) {
        while (true) {
            System.out.println();
            System.out.println("Editing: " + draft);
            System.out.println("1. Change target audience");
            System.out.println("2. Add a book");
            System.out.println("3. Remove a book");
            System.out.println("4. Save as a new recommendation");
            System.out.println("0. Discard");

            switch (readInt("Choice: ")) {
                case 1 -> draft.setTargetAudience(readLine("New target audience: "));
                case 2 -> draft.addBook(new Book(
                        readLine("Author: "),
                        readLine("Title: "),
                        readLine("Genre: "),
                        readInt("Publication year: ")));
                case 3 -> {
                    if (draft.size() == 0) {
                        System.out.println("The list is empty.");
                        break;
                    }
                    int index = readInt("Book number to remove: ") - 1;
                    if (index < 0 || index >= draft.size()) {
                        System.out.println("No such book.");
                    } else {
                        System.out.println("Removed " + draft.removeBook(index));
                    }
                }
                case 4 -> {
                    recommendations.add(draft);
                    System.out.println("Saved as recommendation [" + recommendations.size() + "].");
                    return;
                }
                case 0 -> {
                    System.out.println("Discarded.");
                    return;
                }
                default -> System.out.println("Invalid choice.");
            }
        }
    }

    private static String readLine(String prompt) {
        while (true) {
            System.out.print(prompt);
            String line = scanner.nextLine().trim();
            if (!line.isEmpty()) {
                return line;
            }
        }
    }

    private static int readInt(String prompt) {
        while (true) {
            String line = readLine(prompt);
            try {
                return Integer.parseInt(line);
            } catch (NumberFormatException e) {
                System.out.println("Please enter a number.");
            }
        }
    }
}
