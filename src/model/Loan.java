package model;

import java.time.LocalDate;

public class Loan {

    private final int id;
    private final Member member;
    private final LibraryItem item;
    private final LocalDate borrowDate;
    private final LocalDate dueDate;
    private LocalDate returnDate;

    public Loan(int id, Member member, LibraryItem item, LocalDate borrowDate, LocalDate dueDate) {
        this.id = id;
        this.member = member;
        this.item = item;
        this.borrowDate = borrowDate;
        this.dueDate = dueDate;
        this.returnDate = null;
    }

    public boolean isActive() {
        return this.returnDate == null ;
    }

    public boolean returnLoan() {
        if (this.returnDate != null) {
            return false;
        }
        this.returnDate = LocalDate.now();
        return true;
    }

    public int getId() {
        return id;
    }

    public Member getMember() {
        return member;
    }

    public LibraryItem getItem() {
        return item;
    }

    public LocalDate getBorrowDate() {
        return borrowDate;
    }

    public LocalDate getDueDate() {
        return dueDate;
    }

    public LocalDate getReturnDate() {
        return returnDate;
    }

    @Override
    public String toString() {
        return "Loan [id=" + id + ", member=" + member +
               ", item=" + item + ", borrowDate=" + borrowDate +
               ", dueDate=" + dueDate + ", returnDate=" + returnDate + ", status=" +(isActive() ? "ACTIVE" : "RETURNED") + "]";
    }
}
