 import java.util.*;

 public class TestSimple {
    public static void main(String[] args) {
      
        Isbn isbn1 = new Isbn("9781234567890");
        Isbn isbn2 = new Isbn("9781234567890");
        Email email1 = new Email("alice@example.com");
        Email email2 = new Email("bob@example.com");

        System.out.println(isbn1);
        System.out.println("isbn1.equals(isbn2)? " + isbn1.equals(isbn2));

        System.out.println(email1);
        System.out.println("email1.equals(email2)? " + email1.equals(email2));

    
        Book book1 = new Book(isbn1, "Java Basics", "Alice", 2025);
        Book book2 = new Book(isbn2, "Java Basics", "Alice", 2025);
        System.out.println(book1);
        System.out.println("book1.equals(book2)? " + book1.equals(book2));

 
        Member member1 = new Member(1, "Alice", email1, LocalDate.of(2025,1,1));
        Member member2 = new Member(2, "Bob", email2, LocalDate.of(2025,2,1));
        System.out.println(member1);
        System.out.println("member1.equals(member2)? " + member1.equals(member2));

        Loan loan1 = new Loan(book1, member1, LocalDate.now(), LocalDate.now().plusDays(7));
        System.out.println(loan1);
        System.out.println("loan1 actif? " + loan1.getStatus().isActive());
    }
}