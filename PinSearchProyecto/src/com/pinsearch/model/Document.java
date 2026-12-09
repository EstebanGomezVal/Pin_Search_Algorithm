package com.pinsearch.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Representa un documento (pin) con título, descripción y etiquetas.
 * Dos documentos son iguales si tienen el mismo id.
 */
public class Document implements Cloneable, Serializable {
    private static final long serialVersionUID = 1L;

    private final String id;
    private String title;
    private String description;
    private List<String> tags;

    /**
     * Crea un documento.
     * @param id identificador único
     * @param title título
     * @param description descripción
     * @param tags etiquetas (si es null se usa una lista vacía)
     */
    public Document(String id, String title, String description, List<String> tags) {
        this.id = id;
        this.title = title;
        this.description = description;
        this.tags = (tags == null) ? new ArrayList<>() : new ArrayList<>(tags);
    }

    public String getId() { return id; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    /** @return una copia de las etiquetas */
    public List<String> getTags() { return new ArrayList<>(tags); }

    public void setTags(List<String> tags) {
        this.tags = (tags == null) ? new ArrayList<>() : new ArrayList<>(tags);
    }

    /**
     * Devuelve el texto de una parte del documento.
     * @param type la parte que se quiere (título, descripción o etiquetas)
     * @return el texto, o cadena vacía si el campo es null
     */
    public String text(FieldType type) {
        switch (type) {
            case TITLE:
                return title == null ? "" : title;
            case DESCRIPTION:
                return description == null ? "" : description;
            case TAG:
                return String.join(" ", tags);
            default:
                return "";
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Document)) return false;
        Document other = (Document) o;
        return Objects.equals(id, other.id);
    }

    @Override
    public int hashCode() { return Objects.hash(id); }

    @Override
    public String toString() { return "Document[id=" + id + ", title=" + title + "]"; }

    @Override
    public Document clone() {
        try {
            Document copy = (Document) super.clone();
            copy.tags = new ArrayList<>(this.tags);
            return copy;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }
}