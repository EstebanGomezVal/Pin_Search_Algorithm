package com.pinsearch.text;

import java.util.ArrayList;
import java.util.List;

/**
 * Tokenizador básico: pasa a minúsculas y corta en todo lo que no sea
 * letra o dígito. Ejemplo: "Sala Minimalista!" → [sala, minimalista].
 */
public class SimpleTokenizer implements Tokenizer {

    @Override
    public List<String> tokenize(String text) {
        List<String> tokens = new ArrayList<>();
        if (text == null) {
            return tokens;
        }
        // \p{L} = letra, \p{N} = dígito; se corta en todo lo demás.
        String[] parts = text.toLowerCase().split("[^\\p{L}\\p{N}]+");

        // El split puede dejar una cadena vacía al inicio ("¡Hola" -> ["", "hola"]).
        for (String part : parts) {
            if (!part.isEmpty()) {
                tokens.add(part);
            }
        }
        return tokens;
    }
}
