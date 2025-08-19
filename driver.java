import java.util.List;

public class driver {
    public static void main(String[] args) {
        BookDB bookDB = new BookDB("bestsellers.csv");
        List<Book> books = bookDB.getBookData();

        for(Book book : books) {
            book.getDetails();
        }

        //Testing BookQueries
        BookQueries bookQueries = new BookQueries(books);
        System.out.println("Number of books by author 'JJ Smith': " + bookQueries.numberOfBooksByAuthor("JJ Smith"));
        System.out.println("List of unique authors: " + bookQueries.listOfAuthors());
        System.out.println("Books by author 'JJ Smith': " + bookQueries.getBooksByAuthor("JJ Smith"));
        System.out.println("Books with rating 4.5: " + bookQueries.booksByRating(4.5f));
        System.out.println("Books and prices by author 'JJ Smith': " + bookQueries.getBooksAndPricesByAuthor("JJ Smith"));
    }
}
