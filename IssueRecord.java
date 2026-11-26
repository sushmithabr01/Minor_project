public class IssueRecord {

    private int memberId;
    private int bookId;
    private String status;

    public IssueRecord(int memberId, int bookId) {

        this.memberId = memberId;
        this.bookId = bookId;
        this.status = "Active";
    }

    public int getMemberId() {
        return memberId;
    }

    public int getBookId() {
        return bookId;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public void displayIssueRecord() {

        System.out.println("Member ID: " + memberId);
        System.out.println("Book ID: " + bookId);
        System.out.println("Status: " + status);
    }
}
