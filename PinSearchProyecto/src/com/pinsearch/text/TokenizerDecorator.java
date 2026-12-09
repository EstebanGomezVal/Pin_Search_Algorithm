package com.pinsearch.text;

/**
 * Base de los tokenizadores que envuelven a otro (patrón decorador).
 */
public abstract class TokenizerDecorator implements Tokenizer {

    protected final Tokenizer inner;

    /**
     * @param inner el tokenizador que se envuelve
     */
    protected TokenizerDecorator(Tokenizer inner) {
        this.inner = inner;
    }
}
