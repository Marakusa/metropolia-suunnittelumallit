package Prototype;

import java.util.ArrayList;
import java.util.List;

public class Recommendation implements Cloneable {
    private String targetAudience;
    private List<Book> recommendedBooks;

    public Recommendation(String targetAudience) {
        this(targetAudience, new ArrayList<>());
    }

    public Recommendation(String targetAudience, List<Book> recommendedBooks) {
        this.targetAudience = targetAudience;
        this.recommendedBooks = new ArrayList<>(recommendedBooks);
    }

    public String getTargetAudience() {
        return targetAudience;
    }

    public void setTargetAudience(String targetAudience) {
        this.targetAudience = targetAudience;
    }

    public List<Book> getBooks() {
        return List.copyOf(recommendedBooks);
    }

    public void addBook(Book book) {
        recommendedBooks.add(book);
    }

    public Book removeBook(int index) {
        return recommendedBooks.remove(index);
    }

    public int size() {
        return recommendedBooks.size();
    }

    @Override
    public Recommendation clone() {
        try {
            Recommendation copy = (Recommendation) super.clone();
            copy.recommendedBooks = new ArrayList<>();
            for (Book book : recommendedBooks) {
                copy.recommendedBooks.add(book.clone());
            }
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError("Recommendation implements Cloneable", e);
        }
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder("Recommendation for " + targetAudience + " (" + size() + " books)");
        for (int i = 0; i < recommendedBooks.size(); i++) {
            sb.append("\n    ").append(i + 1).append(". ").append(recommendedBooks.get(i));
        }
        return sb.toString();
    }
}
