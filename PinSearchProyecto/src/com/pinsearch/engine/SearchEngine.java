package com.pinsearch.engine;

import com.pinsearch.exception.DocumentNotFoundException;
import com.pinsearch.exception.EmptyQueryException;
import com.pinsearch.exception.IndexCorruptedException;
import com.pinsearch.index.InvertedIndex;
import com.pinsearch.index.Trie;
import com.pinsearch.io.IndexStorage;
import com.pinsearch.model.Document;
import com.pinsearch.model.FieldType;
import com.pinsearch.model.SearchResult;
import com.pinsearch.ranking.Scorer;
import com.pinsearch.text.Tokenizer;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * Motor de búsqueda: coordina el tokenizador, el puntaje, el índice invertido
 * y el árbol de sugerencias.
 *
 * @param <D> tipo de documento que indexa
 */
public class SearchEngine<D extends Document> {
    /** Máximo de sugerencias que devuelve {@link #suggest(String)}. */
    public static final int MAX_SUGGESTIONS = 5;

    private final Tokenizer tokenizer;
    private Scorer scorer;
    private InvertedIndex<D> index;
    private Trie trie;

    /**
     * Crea un motor vacío. Recibe el tokenizador y el puntaje ya creados
     * (asociación) y crea su propio índice y árbol (agregación).
     *
     * @param tokenizer separa el texto en palabras
     * @param scorer calcula el puntaje de cada palabra
     */
    public SearchEngine(Tokenizer tokenizer, Scorer scorer) {
        this.tokenizer = tokenizer;
        this.scorer = scorer;
        this.index = new InvertedIndex<>();
        this.trie = new Trie();
    }

    /**
     * Agrega un documento: calcula el peso de cada palabra y llena el índice y el árbol.
     *
     * @param doc el documento (si es null, no hace nada)
     */
    public void add(D doc) {
        if (doc == null) {
            return;
        }
        Map<String, Double> weights = new HashMap<>();
        for (FieldType type : FieldType.values()) {
            for (String term : tokenizer.tokenize(doc.text(type))) {
                weights.merge(term, type.getWeight(), Double::sum);
            }
        }
        index.add(doc, weights);
        for (String term : weights.keySet()) {
            trie.insert(term);
        }
    }

    /**
     * Agrega varios documentos.
     *
     * @param docs los documentos (si es null, no hace nada)
     */
    public void addAll(Collection<D> docs) {
        if (docs == null) {
            return;
        }
        for (D doc : docs) {
            add(doc);
        }
    }

    /**
     * Busca los documentos más relevantes para una consulta.
     *
     * @param query texto de la consulta
     * @param k cuántos resultados devolver como máximo
     * @return resultados de mayor a menor puntaje; en empate, el id menor primero
     * @throws EmptyQueryException si no queda ninguna palabra tras tokenizar
     */
    public List<SearchResult<D>> search(String query, int k) {
        Set<String> terms = new LinkedHashSet<>(tokenizer.tokenize(query));
        if (terms.isEmpty()) {
            throw new EmptyQueryException();
        }
        Map<String, Double> scores = new HashMap<>();
        for (String term : terms) {
            int docFreq = index.docFreq(term);
            for (Map.Entry<String, Double> entry : index.postingsOf(term).entrySet()) {
                double value = scorer.score(entry.getValue(), docFreq, index.size());
                scores.merge(entry.getKey(), value, Double::sum);
            }
        }
        List<SearchResult<D>> results = new ArrayList<>();
        for (Map.Entry<String, Double> entry : scores.entrySet()) {
            results.add(new SearchResult<>(index.get(entry.getKey()), entry.getValue()));
        }
        Collections.sort(results);
        int limit = Math.max(0, Math.min(k, results.size()));
        return new ArrayList<>(results.subList(0, limit));
    }

    /**
     * Sugiere palabras que empiezan con el prefijo dado.
     *
     * @param prefix inicio de una palabra
     * @return hasta {@value #MAX_SUGGESTIONS} palabras en orden alfabético;
     *         lista vacía si el prefijo queda vacío
     */
    public List<String> suggest(String prefix) {
        if (prefix == null) {
            return new ArrayList<>();
        }
        String clean = prefix.toLowerCase().trim();
        if (clean.isEmpty()) {
            return new ArrayList<>();
        }
        return trie.withPrefix(clean, MAX_SUGGESTIONS);
    }

    /**
     * Quita un documento del índice. Limitación conocida: la palabra no se
     * borra del árbol, así que {@link #suggest(String)} puede sugerir una
     * palabra que ya no existe.
     *
     * @param id id del documento
     * @throws DocumentNotFoundException si el id no existe
     */
    public void remove(String id) throws DocumentNotFoundException {
        index.remove(id);
    }

    /** @return cuántos documentos hay indexados */
    public int size() {
        return index.size();
    }

    /**
     * Cambia la forma de calcular el puntaje (polimorfismo).
     *
     * @param scorer el nuevo puntaje
     */
    public void setScorer(Scorer scorer) {
        this.scorer = scorer;
       
    }
    
    /**
     * Guarda el índice en un archivo.
     * @param path ruta del archivo
     * @throws IOException si no se puede escribir
     */
    public void saveIndex(String path) throws IOException {
        IndexStorage.save(index, path);
    }

    /**
     * Carga un índice guardado y reconstruye el árbol de sugerencias.
     * @param path ruta del archivo
     * @throws IndexCorruptedException si el archivo no se puede leer
     */
    public void loadIndex(String path) throws IndexCorruptedException {
        index = IndexStorage.load(path);
        trie = new Trie();
        for (String term : index.terms()) {
            trie.insert(term);
        }
    }
}