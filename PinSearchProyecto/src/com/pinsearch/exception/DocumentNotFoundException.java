package com.pinsearch.exception;

/**
 * Se lanza cuando se busca o se quita un documento que no existe en el índice.
 */
public class DocumentNotFoundException extends Exception {
    private static final long serialVersionUID = 1L;

    private final String id;

    /**
     * @param id el id del documento que no se encontró
     */
    public DocumentNotFoundException(String id) {
        super("No existe el documento: " + id);
        this.id = id;
    }

    /** @return el id que no se encontró */
    public String getId() { return id; }
}