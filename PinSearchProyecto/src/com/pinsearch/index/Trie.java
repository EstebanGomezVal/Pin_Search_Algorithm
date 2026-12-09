package com.pinsearch.index;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/**
 * Árbol de prefijos: cada letra es una rama. Se usa para sugerir palabras
 * a partir de las primeras letras.
 */
public class Trie implements Serializable {
    private static final long serialVersionUID = 1L;

    private static class Node implements Serializable {
        private static final long serialVersionUID = 1L;

        // TreeMap deja las letras ordenadas, así las palabras salen en orden alfabético.
        Map<Character, Node> children = new TreeMap<>();
        boolean end; // aquí termina una palabra
    }

    private final Node root = new Node();

    /**
     * Inserta una palabra en el árbol.
     * @param word la palabra (si es null o vacía, no hace nada)
     */
    public void insert(String word) {
        if (word == null || word.isEmpty()) {
            return;
        }
        Node current = root;
        for (char c : word.toCharArray()) {
            current = current.children.computeIfAbsent(c, k -> new Node());
        }
        current.end = true;
    }

    /**
     * Busca las palabras que empiezan con el prefijo.
     * @param prefix letras iniciales
     * @param max cuántas palabras devolver como máximo
     * @return palabras en orden alfabético (vacía si no hay coincidencias)
     */
    public List<String> withPrefix(String prefix, int max) {
        List<String> out = new ArrayList<>();
        if (prefix == null || max <= 0) {
            return out;
        }
        Node current = root;
        for (char c : prefix.toCharArray()) {
            current = current.children.get(c);
            if (current == null) {
                return out;
            }
        }
        collect(current, new StringBuilder(prefix), out, max);
        return out;
    }

    // Recorre en profundidad: agrega la letra, baja y la quita para probar el siguiente hijo.
    private void collect(Node node, StringBuilder sb, List<String> out, int max) {
        if (out.size() >= max) return;
        if (node.end) out.add(sb.toString());
        for (Map.Entry<Character, Node> e : node.children.entrySet()) {
            sb.append(e.getKey());
            collect(e.getValue(), sb, out, max);
            sb.deleteCharAt(sb.length() - 1);
        }
    }
}
