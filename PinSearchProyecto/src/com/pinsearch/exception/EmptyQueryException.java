package com.pinsearch.exception;

/**
 * Se lanza cuando la consulta no tiene palabras útiles, por ejemplo "de la"
 * o solo espacios. Es unchecked, así que no hace falta declararla.
 */
public class EmptyQueryException extends RuntimeException {
    private static final long serialVersionUID = 1L;

    public EmptyQueryException() {
        super("La consulta está vacía o solo contiene palabras vacías.");
    }
}
