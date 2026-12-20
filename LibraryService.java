package service;

import java.util.ArrayList;
import model.Book;

public class LibraryService {

    private ArrayList<Book> books = new ArrayList<>();

    public boolean addBook(Book book) {

        if (searchBook(book.getBookId()) != null) {
            return false;
        }

        books.add(book);
        return true;
    }

    public ArrayList<Book> getAllBooks() {
        return books;
    }

    public Book searchBook(String id) {

        for (Book b : books) {

            if (b.getBookId().equalsIgnoreCase(id)) {
                return b;
            }
        }

        return null;
    }

    public boolean updateBook(String id,
                              String title,
                              String author,
                              String publisher,
                              int quantity) {

        Book b = searchBook(id);

        if (b != null) {

            b.setTitle(title);
            b.setAuthor(author);
            b.setPublisher(publisher);
            b.setQuantity(quantity);

            return true;
        }

        return false;
    }

    public boolean deleteBook(String id) {

        Book b = searchBook(id);

        if (b != null) {
            books.remove(b);
            return true;
        }

        return false;
    }
}
