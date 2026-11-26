import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;

public class Library extends LibraryOperations {

    private ArrayList<Book> books = new ArrayList<>();
    private ArrayList<LibraryMember> members = new ArrayList<>();

    private HashMap<Integer, Book> bookMap = new HashMap<>();

    private LinkedHashMap<Integer, IssueRecord> issueRecords =
            new LinkedHashMap<>();

    private HashSet<Integer> issuedBookIds = new HashSet<>();

    private int nextMemberId = 1001;
    private int nextIssueId = 1;

    @Override
    public void addBook(Book book) {

        if (bookMap.containsKey(book.getBookId())) {
            System.out.println("Book ID already exists!");
            return;
        }

        books.add(book);
        bookMap.put(book.getBookId(), book);

        System.out.println("Book Added Successfully!");
    }

    @Override
    public void displayBooks() {

        if (books.isEmpty()) {
            System.out.println("No books available.");
            return;
        }

        for (Book book : books) {
            book.displayBookDetails();
            System.out.println("----------------------");
        }

        System.out.println("Total Books: " + books.size());

        System.out.println("Unavailable Books:");

        for (Book book : books) {
            if (book.getAvailableCopies() == 0) {
                System.out.println(book.getBookName());
            }
        }
    }

    public void searchBook(int bookId) {

        Book book = bookMap.get(bookId);

        if (book != null) {
            book.displayBookDetails();
        } else {
            System.out.println("Book Not Found!");
        }
    }

    public void registerStudent(String name, String contact,
                                String department, int year) {

        Student student = new Student(
                nextMemberId, name, contact, department, year);

        members.add(student);

        System.out.println("Student Registered Successfully!");
        System.out.println("Member ID: " + nextMemberId);

        nextMemberId++;
    }

    public void registerFaculty(String name, String contact,
                                String department, String designation) {

        Faculty faculty = new Faculty(
                nextMemberId, name, contact, department, designation);

        members.add(faculty);

        System.out.println("Faculty Registered Successfully!");
        System.out.println("Member ID: " + nextMemberId);

        nextMemberId++;
    }

    public void displayAllMembers() {

        if (members.isEmpty()) {
            System.out.println("No Members Registered.");
            return;
        }

        for (LibraryMember member : members) {
            member.displayMemberDetails();
            System.out.println("----------------------");
        }
    }

    public void searchMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                member.displayMemberDetails();
                return;
            }
        }

        System.out.println("Member Not Found!");
    }

    private LibraryMember findMember(int memberId) {

        for (LibraryMember member : members) {

            if (member.getMemberId() == memberId) {
                return member;
            }
        }

        return null;
    }

    @Override
    public void issueBook(int bookId, int memberId) {

        LibraryMember member = findMember(memberId);
        Book book = bookMap.get(bookId);

        if (member == null) {
            System.out.println("Member Not Found!");
            return;
        }

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        if (book.getAvailableCopies() <= 0) {
            System.out.println("No Copies Available!");
            return;
        }

        book.setAvailableCopies(book.getAvailableCopies() - 1);

        IssueRecord record = new IssueRecord(memberId, bookId);

        issueRecords.put(nextIssueId, record);

        issuedBookIds.add(bookId);

        nextIssueId++;

        System.out.println("Book Issued Successfully!");
        System.out.println("Member: " + member.getMemberName());
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: "
                           + book.getAvailableCopies());
    }

    @Override
    public void returnBook(int bookId, int memberId) {

        Book book = bookMap.get(bookId);

        if (book == null) {
            System.out.println("Book Not Found!");
            return;
        }

        IssueRecord activeRecord = null;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId &&
                record.getMemberId() == memberId &&
                record.getStatus().equals("Active")) {

                activeRecord = record;
                break;
            }
        }

        if (activeRecord == null) {
            System.out.println("No Active Issue Record Found!");
            return;
        }

        activeRecord.setStatus("Returned");

        book.setAvailableCopies(book.getAvailableCopies() + 1);

        boolean stillIssued = false;

        for (IssueRecord record : issueRecords.values()) {

            if (record.getBookId() == bookId &&
                record.getStatus().equals("Active")) {

                stillIssued = true;
                break;
            }
        }

        if (!stillIssued) {
            issuedBookIds.remove(bookId);
        }

        System.out.println("Book Returned Successfully!");
        System.out.println("Book: " + book.getBookName());
        System.out.println("Available Copies: "
                           + book.getAvailableCopies());
    }

    public void displayIssuedBooks(boolean activeOnly) {

        if (issueRecords.isEmpty()) {
            System.out.println("No Issue Records Found!");
            return;
        }

        for (IssueRecord record : issueRecords.values()) {

            if (!activeOnly ||
                record.getStatus().equals("Active")) {

                Book book = bookMap.get(record.getBookId());

                System.out.println("Member ID: "
                                   + record.getMemberId());

                System.out.println("Book ID: "
                                   + record.getBookId());

                System.out.println("Book Name: "
                                   + book.getBookName());

                System.out.println("Status: "
                                   + record.getStatus());

                System.out.println("----------------------");
            }
        }
    }
    
    public void generateReport() {

        int totalCopies = 0;
        int activeIssues = 0;
        int unavailableBooks = 0;

        for (Book book : books) {

            totalCopies += book.getAvailableCopies();

            if (book.getAvailableCopies() == 0) {
                unavailableBooks++;
            }
        }

        for (IssueRecord record : issueRecords.values()) {

            if (record.getStatus().equals("Active")) {
                activeIssues++;
            }
        }

        System.out.println("\n===== LIBRARY REPORT =====");

        System.out.println("Total Books: " + books.size());

        System.out.println("Total Members: " + members.size());

        System.out.println("Active Issues: " + activeIssues);

        System.out.println("Available Copies: " + totalCopies);

        System.out.println("Unavailable Books: " + unavailableBooks);
    }
}
