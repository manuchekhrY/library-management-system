import factory.LibraryItemFactory;
import factory.MemberFactory;
import model.LibraryItem;
import model.Loan;
import model.Member;
import service.Library;
import util.Validator;

private final Library library = new Library();
private final LibraryItemFactory itemFactory = new LibraryItemFactory();
private final Scanner scanner = new Scanner(System.in);
private final MemberFactory memberFactory = new MemberFactory();

void main() {

    library.addItem(itemFactory.createBook("Learn Java", 2008, "Author B.", "ISBN8"));
    library.addItem(itemFactory.createBook("Java Fundamentals", 2011, "Author C.", "ISBN9"));
    library.addItem(itemFactory.createMagazine("Daily Habits", 2019, "GPT public", 3103));

    int choice = -1;

    while (choice != 0) {

        System.out.println("***** Welcome to the Library *****");

        displayMenu();

        System.out.println();

        choice = readInt("Enter choice: ");
        try {
            switch (choice) {
                case 1 -> viewAllItems();
                case 2 -> addBook();
                case 3 -> addMagazine();
                case 4 -> removeItem();
                case 5 -> findById();
                case 6 -> registerMember();
                case 7 -> viewMembers();
                case 8 -> removeMember();
                case 9 -> borrowItem();
                case 10 -> returnItem();
                case 11 -> viewActiveLoans();
                case 12 -> viewAllLoans();
                case 13 -> viewLoansByMember();
                case 0 -> System.out.println("Thank you for using our library!");
                default -> System.out.println("Invalid choice. Try again.");
            }
        } catch (Exception ex) {
            System.out.println("Error: " + ex.getMessage());
        }
    }
}

private int readInt(String message) {
    while (true) {
        System.out.print(message);

        try {
            return Integer.parseInt(scanner.nextLine().strip());
        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Try again.");
        }
    }
}

private String readNonBlank(String prompt, String fieldName) {

    while (true) {
        System.out.print(prompt);

        String value = scanner.nextLine();

        try {
            Validator.requireNotBlank(value, fieldName);
            return value;

        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        }
    }
}

private void displayMenu() {
    System.out.println("1. View all items");
    System.out.println("2. Add book");
    System.out.println("3. Add magazine");
    System.out.println("4. Remove item");
    System.out.println("5. Find item by ID");
    System.out.println("6. Register member");
    System.out.println("7. View all members");
    System.out.println("8. Remove member");
    System.out.println("9. Borrow item");
    System.out.println("10. Return item");
    System.out.println("11. View active loans");
    System.out.println("12. View all loans");
    System.out.println("13. View loans by member");
    System.out.println("0. Exit");

    System.out.println();
}

private void viewAllItems() {
    if (library.getItems().isEmpty()) {
        System.out.println("There are no items in the library.");
    }
    for (LibraryItem item : library.getItems().values()) {
        System.out.println(item);
    }
}

private void addBook() {

    String title = readNonBlank("Enter title: ", "Title");

    int year = readInt("Enter book's publication year: ");

    String author = readNonBlank("Enter book's author: ", "Author");

    String isbn = readNonBlank("Enter book's ISBN: ", "ISBN");

    if (library.addItem(itemFactory.createBook(title, year, author, isbn))) {
        System.out.println("Book successfully added.");
    }else  {
        System.out.println("Something went wrong.");
    }
}

private void addMagazine() {
    System.out.print("Enter magazine title: ");
    String title = scanner.nextLine();

    int year = readInt("Enter magazine publication year: ");

    System.out.print("Enter magazine publisher name: ");
    String publisher = scanner.nextLine();

    int issueNumber = readInt("Enter magazine issue number: ");

    if (library.addItem(itemFactory.createMagazine(title, year, publisher, issueNumber))) {
        System.out.println("Magazine successfully added.");
    } else {
        System.out.println("Something went wrong.");
    }
}

private void removeItem() {

    int id = readInt("Enter id number of item to remove: ");

    if (library.removeItem(id)) {
        System.out.println("Item successfully removed.");
    } else  {
        System.out.println("Unable to remove item.");    }
}

private void findById() {

    int id = readInt("Enter id number of item to find: ");

    Optional<LibraryItem> item = library.findItemById(id);

    if(item.isPresent()) {
        //try to call sout item only
        System.out.println(item.get());
    }else {
        System.out.println("Item not found. Try again.");
    }
}

private void registerMember() {
    System.out.print("Enter member name: ");
    String name = scanner.nextLine();

    System.out.print("Enter member email: ");
    String email = scanner.nextLine();

    if(library.registerMember(memberFactory.createMember(name, email))) {
        System.out.println("Member successfully registered.");
    }else {
        System.out.println("Member not registered. Try again.");
    }
}

private void viewMembers() {
    if(library.getMembers().isEmpty()) {
        System.out.println("No members found.");
    }
    for (Member member : library.getMembers().values()) {
        System.out.println(member);
    }
}

private void removeMember() {

    int id = readInt("Enter id number of member to remove: ");

    if (library.removeMember(id)) {
        System.out.println("Member successfully removed.");
    }else  {
        System.out.println("Member not removed. Try again.");
    }

}

private void borrowItem() {

    int memberId = readInt("Enter id number of member who borrows: ");

    int itemId = readInt("Enter id number of item to borrow: ");

    if(library.borrowItem(memberId, itemId)) {
        System.out.println("Item successfully borrowed.");
    } else  {
        System.out.println("Something went wrong.");
    }
}

private void returnItem() {

    int loanId = readInt("Enter loan id to return item: ");

    if(library.returnItem(loanId)) {
        System.out.println("Item successfully returned.");
    } else  {
        System.out.println("Something went wrong.");
    }
}

private void viewActiveLoans() {
    List<Loan> activeLoans = library.getActiveLoans();

    if (activeLoans.isEmpty()) {
        System.out.println("There are no active loans");
        return;
    }

    activeLoans.forEach(System.out::println);
}

private void viewAllLoans() {

    List<Loan> allLoans = library.getAllLoans();

    if(allLoans.isEmpty()) {
        System.out.println("There are no loans");
        return;
    }

    allLoans.forEach(System.out::println);
}

private void viewLoansByMember() {

    int memberId = readInt("Enter member id to view his/her loans: ");

    List<Loan> loans = library.getLoansByMember(memberId);

    if(loans.isEmpty()) {
        System.out.println("There are no loans for member " + memberId);
        return;
    }

    loans.forEach(System.out::println);
}
