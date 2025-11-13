import java.util.*;
public record isbn2(String value) {
    public Isbn {
        if (value == null || !value.matches("\\d{13}")) {
            throw new IllegalArgumentException("ISBN invalide (13 chiffres requis)");
        }
    }
}