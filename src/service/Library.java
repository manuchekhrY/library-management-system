package service;

import model.*;

import java.time.LocalDate;
import java.util.*;

public class Library {

    private final Map<Integer, LibraryItem> items;
    private final Map<Integer, Member> members;
    private final Map<Integer, Loan> loans;
    private int nextLoanId = 1;

    public Library() {
        items = new HashMap<>();
        members = new HashMap<>();
        loans = new HashMap<>();
    }

    public boolean borrowItem(int memberId, int itemId) {
        Optional<LibraryItem> libraryItem = findItemById(itemId);
        Optional<Member> member = findMemberById(memberId);

        if (libraryItem.isEmpty() || member.isEmpty()) {
            return false;
        }

        LibraryItem item = libraryItem.get();
        Member borrower = member.get();

        if (!(item instanceof Borrowable borrowableItem) || !item.isAvailable()) {
            return false;
        }


        LocalDate borrowedDate = LocalDate.now();
        LocalDate dueDate = borrowedDate.plusDays(14);

        Loan loan = new Loan(nextLoanId, borrower, item, borrowedDate, dueDate);
        loans.put(nextLoanId, loan);

        nextLoanId++;

        borrowableItem.borrow();

        return true;
    }

    public boolean returnItem(int loanId) {

        Loan loan = loans.get(loanId);
        if (loan == null || !loan.isActive()) {
            return false;
        }

        if (!loan.returnLoan()) {
            return false;
        }

        LibraryItem item = loan.getItem();
        Borrowable borrowable = (Borrowable) item;
        borrowable.returnItem();

        return true;
    }

    public boolean addItem(LibraryItem item) {
        if (items.containsKey(item.getId())) {
            return false;
        }

        items.put(item.getId(), item);
        return true;
    }

    public boolean registerMember(Member member) {

        if (members.containsKey(member.getId())) {
            return false;
        }

        members.put(member.getId(), member);
        return true;
    }

    public Optional<LibraryItem> findItemById(int id) {
        return Optional.ofNullable(items.get(id));
    }

    public Optional<Member> findMemberById(int id) {
        return Optional.ofNullable(members.get(id));
    }

    public List<Loan> getAllLoans(){

        return new ArrayList<>(loans.values());
    }

    public List<Loan> getLoansByMember(int memberId) {
        List<Loan> memberLoans = new ArrayList<>();

        for (Loan loan : loans.values()) {
            if (loan.getMember().getId() == memberId) {
                memberLoans.add(loan);
            }
        }
        return memberLoans;
    }

    public List<Loan> getActiveLoans() {
        List<Loan> activeLoan = new ArrayList<>();

        for (Loan loan : loans.values()) {
            if (loan.isActive()) {
                activeLoan.add(loan);
            }
        }

        return activeLoan;
    }

    public boolean removeItem(int id) {

        for(Loan loan : loans.values()) {
            if (loan.getItem().getId() == id && loan.isActive())
                return false;
        }

        return items.remove(id) != null;
    }

    public boolean removeMember(int id) {

        for (Loan loan : loans.values()) {
            if (loan.getMember().getId() == id && loan.isActive()) {
                return false;
            }
        }
        return members.remove(id) != null;
    }

    public Map<Integer, LibraryItem> getItems() {
        return Collections.unmodifiableMap(items);
    }
    public Map<Integer,Member> getMembers() {
        return Collections.unmodifiableMap(members);
    }
}