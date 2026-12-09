package com.pinsearch.index;

import com.pinsearch.exception.DocumentNotFoundException;
import com.pinsearch.model.Document;

import java.io.Serializable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/**
 * Índice invertido: relaciona cada palabra con los documentos donde aparece
 * y con el peso que tiene en cada uno.
 *
 * @param <D> tipo de documento que guarda el índice
 */
public class InvertedIndex<D extends Document> implements Serializable {
    private static final long serialVersionUID = 1L;

    private final Map<String, Map<String, Double>> postings = new HashMap<>();
    private final Map<String, D> docs = new HashMap<>();

    /**
     * Agrega un documento al índice.
     * @param doc el documento
     * @param weights mapa palabra → peso de esa palabra en el documento
     */
    public void add(D doc, Map<String, Double> weights) {
        if (doc == null || weights == null) {
            return;
        }
        docs.put(doc.getId(), doc);
        for (Map.Entry<String, Double> entry : weights.entrySet()) {
            postings.computeIfAbsent(entry.getKey(), k -> new HashMap<>())
                    .put(doc.getId(), entry.getValue());
        }
    }

    /**
     * Quita un documento del índice.
     * @param id id del documento
     * @throws DocumentNotFoundException si el id no existe
     */
    public void remove(String id) throws DocumentNotFoundException {
        if (!docs.containsKey(id)) {
            throw new DocumentNotFoundException(id);
        }
        docs.remove(id);
        for (Map<String, Double> porDocumento : postings.values()) {
            porDocumento.remove(id);
        }
        postings.values().removeIf(Map::isEmpty);
    }

    /**
     * @param id id del documento
     * @return el documento, o null si no existe
     */
    public D get(String id) {
        return docs.get(id);
    }

    /**
     * @param term una palabra
     * @return mapa id → peso de esa palabra (vacío si no existe), solo lectura
     */
    public Map<String, Double> postingsOf(String term) {
        Map<String, Double> result = postings.get(term);
        if (result == null) {
            return Collections.emptyMap();
        }
        return Collections.unmodifiableMap(result);
    }

    /**
     * @param term una palabra
     * @return en cuántos documentos aparece
     */
    public int docFreq(String term) {
        return postingsOf(term).size();
    }

    /** @return cuántos documentos hay */
    public int size() {
        return docs.size();
    }

    /** @return todas las palabras del índice, solo lectura */
    public Set<String> terms() {
        return Collections.unmodifiableSet(postings.keySet());
    }
}