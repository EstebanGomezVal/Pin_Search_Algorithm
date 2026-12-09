package com.pinsearch.exception;

/**
 * Se lanza cuando un índice guardado no se puede leer: no existe,
 * está dañado o no es un índice.
 */
public class IndexCorruptedException extends Exception {
    private static final long serialVersionUID = 1L;

    private final String path;

    /**
     * @param path ruta del archivo que no se pudo leer
     * @param cause la excepción original
     */
    public IndexCorruptedException(String path, Throwable cause) {
        super("Índice dañado o ilegible: " + path, cause);
        this.path = path;
    }

    /** @return la ruta del archivo que falló */
    public String getPath() { return path; }
}
