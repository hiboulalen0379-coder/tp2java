import java.util.*;
public class Library {
    private final List<Book> books = new ArrayList<>();
    private final List<Member> members = new ArrayList<>();
    private final List<Loan> loans = new ArrayList<>();


    public void addBook(Book book) {
        if (book != null) {
            books.add(book);
        }
    }

   
    public void registerMember(Member member) {
        if (member != null) {
            members.add(member);
        }
    }

  
    public void loanBook(Book book, Member member, LocalDate loanDate, LocalDate dueDate) {
        if (book != null && member != null) {
            Loan loan = new Loan(book, member, loanDate, dueDate);
            loans.add(loan);
        }
    }
    public List<Book> getBooks() {
        return Collections.unmodifiableList(books); 
    }
    public List<Member> getMembers() {
        return Collections.unmodifiableList(members);
    }
    public List<Loan> getLoans() {
        return Collections.unmodifiableList(loans);
    }
    public List<Loan> getCurrentLoans() {
        List<Loan> activeLoans = new ArrayList<>();
        for (Loan loan : loans) {
            if (loan.getStatus().isActive()) {
                activeLoans.add(loan);
            }
        }
        return Collections.unmodifiableList(activeLoans);
    }
}