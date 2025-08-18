package utils;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;

public class Validadores {

    public static String titulo(String t) {
        if (t == null || t.trim().isEmpty()) {
            throw new IllegalArgumentException("Título é obrigatório.");
        }
        return t.trim();
    }

    public static LocalDate dataISO(String raw) {
        try {
            return LocalDate.parse(raw.trim());
        } catch (DateTimeParseException e) {
            throw new IllegalArgumentException("Data inválida. Use o formato yyyy-MM-dd.");
        }
    }
}
