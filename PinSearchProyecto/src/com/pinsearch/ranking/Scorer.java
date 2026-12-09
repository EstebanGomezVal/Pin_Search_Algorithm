package com.pinsearch.ranking;

/**
 * Calcula el puntaje de una palabra en un documento.
 */
public interface Scorer {

    /**
     * @param weight peso de la palabra en el documento
     * @param docFreq en cuántos documentos aparece la palabra
     * @param totalDocs cuántos documentos hay en total
     * @return el puntaje de la palabra en ese documento
     */
    double score(double weight, int docFreq, int totalDocs);
}