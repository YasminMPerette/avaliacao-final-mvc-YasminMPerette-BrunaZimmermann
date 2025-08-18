package model;

public enum Prioridade {
    BAIXA, MEDIA, ALTA;

    public static Prioridade fromString(String raw) {
        String s = raw == null ? "" : raw.trim().toUpperCase();
        switch (s) {
            case "ALTA": return ALTA;
            case "MÉDIA": return MEDIA;
            case "BAIXA": return BAIXA;
            default: throw new IllegalArgumentException("Prioridade inválida (use: BAIXA, MEDIA, ALTA).");
        }
    }
}


