package model;

import util.Validator;

import java.time.Year;

public abstract class LibraryItem {

    private final int id;
    private String title;
    private int publicationYear;
    private boolean available;

    public LibraryItem(int id, String title, int publicationYear) {

        Validator.requirePositive(id, "ID");
        Validator.requireNotBlank(title, "Title");
        Validator.requireInRange(publicationYear, 1, Year.now().getValue(), "Publication Year");

        this.id = id;
        this.title = title;
        this.publicationYear = publicationYear;
        this.available = true;
    }

    protected void markAsBorrowed() {
        this.available = false;
    }

    protected void markAsAvailable() {
        this.available = true;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        Validator.requireNotBlank(title, "Title");
        this.title = title;
    }

    public int getPublicationYear() {
        return publicationYear;
    }

    public void setPublicationYear(int publicationYear) {
        Validator.requireInRange(publicationYear, 1, Year.now().getValue(), "Publication year");
        this.publicationYear = publicationYear;
    }

    public boolean isAvailable() {
        return available;
    }

    public abstract String getItemType();

    public void updateDetails(String title, int publicationYear) {

        Validator.requireNotBlank(title, "Title");
        Validator.requireInRange(publicationYear, 1, Year.now().getValue(), "Publication year");

        this.title = title;
        this.publicationYear = publicationYear;
    }

    @Override
    public String toString() {
        return getItemType() + ": [id=" + id + ", title=" + title + ", year=" + publicationYear;

    }
}
