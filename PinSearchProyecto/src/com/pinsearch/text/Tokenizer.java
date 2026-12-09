package com.pinsearch.text;

import java.util.List;

/**
 * Separa un texto en palabras (tokens).
 */
public interface Tokenizer {

    /**
     * @param text texto a separar (puede ser null)
     * @return lista de palabras; nunca null
     */
    List<String> tokenize(String text);
}
