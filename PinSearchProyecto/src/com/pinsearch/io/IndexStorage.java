package com.pinsearch.io;

import com.pinsearch.exception.IndexCorruptedException;
import com.pinsearch.index.InvertedIndex;
import com.pinsearch.model.Document;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * Guarda y carga un {@link InvertedIndex} en un archivo binario
 * (serialización de Java).
 */
public final class IndexStorage {

    private IndexStorage() {
    }

    /**
     * Guarda el índice en un archivo.
     * @param index el índice
     * @param path ruta del archivo destino
     * @param <D> tipo de documento del índice
     * @throws IOException si no se puede escribir
     */
    public static <D extends Document> void save(InvertedIndex<D> index, String path) throws IOException {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream(path))) {
            out.writeObject(index);
        }
    }

    /**
     * Carga un índice desde un archivo.
     * @param path ruta del archivo
     * @param <D> tipo de documento del índice
     * @return el índice leído
     * @throws IndexCorruptedException si no existe, está dañado o no es un índice
     */
    @SuppressWarnings("unchecked") // el cast genérico no se puede revisar en ejecución
    public static <D extends Document> InvertedIndex<D> load(String path) throws IndexCorruptedException {
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(path))) {
            return (InvertedIndex<D>) in.readObject();
        } catch (IOException | ClassNotFoundException e) {
            throw new IndexCorruptedException(path, e);
        }
    }
}
