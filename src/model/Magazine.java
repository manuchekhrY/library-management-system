package model;

import util.Validator;

public class Magazine extends LibraryItem implements Borrowable{

    private String publisher;
    private int issueNumber;

    public Magazine(int id, String title, int publicationYear, String publisher, int issueNumber) {
        super(id, title, publicationYear);

        Validator.requireNotBlank(publisher, "Publisher");
        Validator.requirePositive(issueNumber, "IssueNumber");

        this.publisher = publisher;
        this.issueNumber = issueNumber;
    }

    public void setPublisher(String publisher) {
        Validator.requireNotBlank(publisher, "Publisher");
        this.publisher = publisher;
    }

    public void setIssueNumber(int issueNumber) {
        Validator.requirePositive(issueNumber, "IssueNumber");
        this.issueNumber = issueNumber;
    }

    public String getPublisher() {
        return publisher;
    }

    public int getIssueNumber() {
        return issueNumber;
    }

    @Override
    public String getItemType() {
        return "Magazine";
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
        return super.toString() + ", publisher: " + publisher + ", issueNumber: " + issueNumber + "]";
    }
}
