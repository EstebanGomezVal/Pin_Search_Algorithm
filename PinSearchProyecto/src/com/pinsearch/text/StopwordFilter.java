package com.pinsearch.text;

import java.util.ArrayList;
import java.util.List;

/**
 * Deja que el tokenizador interno separe el texto y luego quita
 * las palabras vacías ("de", "la", etc.).
 */
public class StopwordFilter extends TokenizerDecorator {

    /**
     * @param inner tokenizador que hace la separación inicial
     */
    public StopwordFilter(Tokenizer inner) {
        super(inner);
    }

    @Override
    public List<String> tokenize(String text) {
        StopwordList stopwords = StopwordList.getInstance();
        List<String> result = new ArrayList<>();
        for (String word : inner.tokenize(text)) {
            if (!stopwords.contains(word)) {
                result.add(word);
            }
        }
        return result;
    }
}
