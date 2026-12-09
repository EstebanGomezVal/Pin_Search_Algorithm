package com.pinsearch.ranking;

/**
 * Puntaje tipo TF-IDF: premia las palabras importantes en el documento
 * y poco frecuentes en la colección.
 */
public class TfIdfScorer implements Scorer {

    @Override
    public double score(double weight, int docFreq, int totalDocs) {
        return weight * Math.log(1.0 + (double) totalDocs / docFreq);
    }
}