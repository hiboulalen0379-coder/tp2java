import java.util.*;
public final class isbn {
    private final String value;

    public Isbn(String value) {
        if (value == null || !value.matches("\\d{13}")) {
            throw new IllegalArgumentException("ISBN invalide (doit contenir 13 chiffres)");
        }
        this.value = value;
    }
}