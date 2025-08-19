import java.util.*;

public class BookQueries {
    private List<Book> books;
    public BookQueries(List<Book> books) {
        this.books = books;
    }

    public int numberOfBooksByAuthor(String author) {
        HashSet<String> set = new HashSet<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().equals(author.toLowerCase())) {
                set.add(book.getTitle());
            }
        }
        return set.size();
    }

    public HashSet<String> listOfAuthors() {
        HashSet<String> set = new HashSet<>();
        for (Book book : books) {
            set.add(book.getAuthor());
        }
        return set;
    }

    public HashSet<String> getBooksByAuthor(String author) {
        HashSet<String> set = new HashSet<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().equals(author.toLowerCase())) {
                set.add(book.getTitle());
            }
        }
        return set;
    }

    public HashSet<String> booksByRating(float rating) {
        HashSet<String> set = new HashSet<>();
        for (Book book : books) {
            if (book.getUserRating() == rating) {
                set.add(book.getTitle());
            }
        }
        return set;
    }

    public HashMap<Float, String> getBooksAndPricesByAuthor(String author) {
        HashMap<Float, String> map = new HashMap<>();
        for (Book book : books) {
            if (book.getAuthor().toLowerCase().equals(author.toLowerCase())) {
                map.put(book.getPrice(), book.getTitle());
            }
        }
        return map;
    }
}
