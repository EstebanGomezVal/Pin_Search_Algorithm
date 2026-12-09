package com.pinsearch.io;

import com.pinsearch.model.Document;

import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

/**
 * Carga documentos desde un CSV con columnas {@code id,title,description,tags}.
 * Las etiquetas van separadas por ";".
 */
public final class CsvDocumentLoader {

    private CsvDocumentLoader() {
    }

    /**
     * Lee el CSV y crea un documento por cada línea válida.
     * Se salta el encabezado, las líneas vacías y las mal formadas.
     * @param path ruta del archivo
     * @return los documentos leídos
     * @throws IOException si el archivo no existe o no se puede leer
     */
    public static List<Document> load(String path) throws IOException {
        List<Document> documents = new ArrayList<>();

        // UTF-8 para que acentos y ñ se lean bien.
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream(path), StandardCharsets.UTF_8))) {

            String line;
            boolean header = true;

            while ((line = reader.readLine()) != null) {
                if (header) {
                    header = false;
                    continue;
                }
                if (line.isBlank()) {
                    continue;
                }

                // Límite 4: lo que sobre (incluso comas) se queda en tags.
                String[] parts = line.split(",", 4);
                if (parts.length < 4) {
                    continue;
                }

                String id = parts[0].trim();
                String title = parts[1].trim();
                String description = parts[2].trim();

                List<String> tags = new ArrayList<>();
                for (String tag : parts[3].split(";")) {
                    String clean = tag.trim();
                    if (!clean.isEmpty()) {
                        tags.add(clean);
                    }
                }

                documents.add(new Document(id, title, description, tags));
            }
        }
        return documents;
    }
}
