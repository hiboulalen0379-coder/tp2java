import java.util.*;
public class member {
    private final int id;
    private final String fullName;
    private final Email email;
    private final LocalDate registrationDate;

    public Member(int id, String fullName, Email email, LocalDate registrationDate) {
        if (id <= 0) {
            throw new IllegalArgumentException("ID doit être positif");
        }
        if (fullName == null || fullName.isEmpty()) {
            throw new IllegalArgumentException("Nom complet obligatoire");
        }
        if (email == null) {
            throw new IllegalArgumentException("Email obligatoire");
        }
        if (registrationDate == null) {
            throw new IllegalArgumentException("Date d'inscription obligatoire");
        }

        this.id = id;
        this.fullName = fullName;
        this.email = email;
        this.registrationDate = registrationDate;
    }

    public int getId() { return id; }
    public String getFullName() { return fullName; }
    public Email getEmail() { return email; }
    public LocalDate getRegistrationDate() { return registrationDate; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Member)) return false;
        Member other = (Member) obj;
        return id == other.id; 
    }

    @Override
    public int hashCode() {
        return Integer.hashCode(id);
    }

    @Override
    public String toString() {
        return fullName + " (" + email + "), inscrit le " + registrationDate;
    }
}