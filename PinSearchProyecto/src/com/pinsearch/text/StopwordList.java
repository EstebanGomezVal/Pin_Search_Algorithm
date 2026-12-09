package com.pinsearch.text;

import java.util.Set;

/**
 * Lista de palabras vacías del español que no aportan a la búsqueda.
 * Es singleton: se obtiene siempre con {@link #getInstance()}.
 */
public final class StopwordList {

    private static final StopwordList INSTANCE = new StopwordList();

    private final Set<String> words;

    private StopwordList() {
        words = Set.of("de", "la", "el", "en", "y", "a", "con", "para",
                "una", "un", "los", "las", "del", "que", "por");
    }

    /** @return la única instancia */
    public static StopwordList getInstance() {
        return INSTANCE;
    }

    /**
     * @param word palabra a revisar (puede ser null)
     * @return true si es palabra vacía
     */
    public boolean contains(String word) {
        return word != null && words.contains(word);
    }
}
