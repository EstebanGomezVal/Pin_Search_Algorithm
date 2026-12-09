package com.pinsearch.model;

/**
 * Resultado de una búsqueda: un documento con su puntaje de relevancia.
 * Su orden natural es de mayor a menor puntaje; en empate, el id menor primero.
 *
 * @param <D> tipo de documento
 */
public class SearchResult<D extends Document> implements Comparable<SearchResult<D>> {
    private final D document;
    private final double score;

    /**
     * Crea un resultado.
     * @param document el documento encontrado
     * @param score su puntaje de relevancia
     */
    public SearchResult(D document, double score) {
        this.document = document;
        this.score = score;
    }

    /** @return el documento */
    public D getDocument() { return document; }

    /** @return el puntaje */
    public double getScore() { return score; }

    @Override
    public int compareTo(SearchResult<D> other) {
        int c = Double.compare(other.score, this.score);
        return c != 0 ? c :
                this.document.getId().compareTo(other.document.getId());
    }

    @Override
    public String toString() {
        return document.getId() + " -> " + score;
    }
}