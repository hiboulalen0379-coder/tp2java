import java.util.*;
public class Loan {
    private final Book book;
    private final Member member;
    private final LocalDate loanDate;
    private final LocalDate dueDate;
    private LoanStatus status;

    public Loan(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book == null) throw new IllegalArgumentException("Book obligatoire");
        if (member == null) throw new IllegalArgumentException("Member obligatoire");
        if (loanDate == null || dueDate == null) throw new IllegalArgumentException("Dates obligatoires");
        if (dueDate.isBefore(loanDate)) throw new IllegalArgumentException("dueDate doit être après loanDate");

        this.book = book;
        this.member = member;
        this.loanDate = loanDate;
        this.dueDate = dueDate;

        
        
        if (LocalDate.now().isAfter(dueDate)) {
            this.status = LoanStatus.LATE;
        } else {
            this.status = LoanStatus.ONGOING;
        }
    }

    public Book getBook() { return book; }
    public Member getMember() { return member; }
    public LocalDate getLoanDate() { return loanDate; }
    public LocalDate getDueDate() { return dueDate; }
    public LoanStatus getStatus() { return status; }

    public void setStatus(LoanStatus newStatus) {
        if (status.canTransitionTo(newStatus)) {
            status = newStatus;
        } else {
            throw new IllegalArgumentException("Impossible de changer le statut");
        }
    }
    @Override
    public String toString() {
        return book.getTitle() + " prêté à " + member.getFullName() +
                ", du " + loanDate + " au " + dueDate +
                ", statut: " + status;
    }
}