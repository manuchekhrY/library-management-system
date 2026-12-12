package model;

import util.Validator;

public class Book extends LibraryItem implements Borrowable {

    private String author;
    private String isbn;

    public Book(int id, String title, int publicationYear, String author, String isbn) {
        super(id, title, publicationYear);

        Validator.requireNotBlank(author, "Author");
        Validator.requireNotBlank(isbn, "ISBN");

        this.author = author;
        this.isbn = isbn;
    }

    public void setAuthor(String author) {
        Validator.requireNotBlank(author, "Author");
        this.author = author;
    }

    public void setIsbn(String isbn) {
        Validator.requireNotBlank(isbn, "ISBN");
        this.isbn = isbn;
    }

    public String getAuthor() {
        return author;
    }

    public String getIsbn() {
        return isbn;
    }

    @Override
    public String getItemType() {
        return "Book";
    }

    @Override
    public void borrow() {
        markAsBorrowed();
    }

    @Override
    public void returnItem() {
        markAsAvailable();
    }

    @Override
    public String toString() {
        return super.toString() + ", author: " + author + ", isbn: " + isbn + "]";
    }
}
