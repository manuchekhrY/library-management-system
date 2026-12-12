package factory;

import model.Book;
import model.Magazine;

public class LibraryItemFactory {

    private int nextItemId = 1;

    public Book createBook(String title, int year, String author, String isbn) {

        Book book = new Book(nextItemId, title, year, author, isbn);

        nextItemId++;

        return book;
    }

    public Magazine createMagazine(String title, int year, String publisher, int issueNumber) {

        Magazine mag = new Magazine(nextItemId, title, year, publisher, issueNumber);

        nextItemId++;

        return mag;
    }

}
