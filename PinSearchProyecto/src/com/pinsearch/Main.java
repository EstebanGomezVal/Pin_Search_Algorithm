package com.pinsearch;

import com.pinsearch.engine.SearchEngine;
import com.pinsearch.exception.DocumentNotFoundException;
import com.pinsearch.exception.EmptyQueryException;
import com.pinsearch.exception.IndexCorruptedException;
import com.pinsearch.io.CsvDocumentLoader;
import com.pinsearch.model.Document;
import com.pinsearch.model.SearchResult;
import com.pinsearch.ranking.TfIdfScorer;
import com.pinsearch.text.SimpleTokenizer;
import com.pinsearch.text.StopwordFilter;

import java.io.IOException;
import java.util.List;
import java.util.Scanner;

/**
 * Aplicación de consola de PinSearch. Muestra el menú hasta que se elige 0;
 * los errores se muestran en español y el programa sigue.
 */
public class Main {

    public static void main(String[] args) {
        SearchEngine<Document> engine =
                new SearchEngine<>(new StopwordFilter(new SimpleTokenizer()), new TfIdfScorer());

        try (Scanner scanner = new Scanner(System.in)) {
            boolean running = true;

            while (running) {
                printMenu();
                String option = scanner.nextLine().trim();

                try {
                    switch (option) {
                        case "1": {
                            System.out.print("Ruta del CSV: ");
                            String path = scanner.nextLine().trim();
                            List<Document> docs = CsvDocumentLoader.load(path);
                            engine.addAll(docs);
                            System.out.println("Se cargaron " + docs.size() + " documentos.");
                            break;
                        }
                        case "2": {
                            System.out.print("Texto a buscar: ");
                            String text = scanner.nextLine();
                            System.out.print("¿Cuántos resultados (k)? ");
                            int k = Integer.parseInt(scanner.nextLine().trim());
                            List<SearchResult<Document>> results = engine.search(text, k);
                            if (results.isEmpty()) {
                                System.out.println("No se encontraron resultados.");
                            }
                            for (SearchResult<Document> result : results) {
                                System.out.println("  " + result);
                            }
                            break;
                        }
                        case "3": {
                            System.out.print("Prefijo: ");
                            String prefix = scanner.nextLine().trim();
                            System.out.println("Sugerencias: " + engine.suggest(prefix));
                            break;
                        }
                        case "4": {
                            System.out.print("Id del documento a quitar: ");
                            String id = scanner.nextLine().trim();
                            engine.remove(id);
                            System.out.println("Documento " + id + " eliminado.");
                            break;
                        }
                        case "5": {
                            System.out.print("Ruta donde guardar el índice: ");
                            String path = scanner.nextLine().trim();
                            engine.saveIndex(path);
                            System.out.println("Índice guardado en " + path);
                            break;
                        }
                        case "6": {
                            System.out.print("Ruta del índice a cargar: ");
                            String path = scanner.nextLine().trim();
                            engine.loadIndex(path);
                            System.out.println("Índice cargado desde " + path);
                            break;
                        }
                        case "0":
                            running = false;
                            System.out.println("¡Hasta luego!");
                            break;
                        default:
                            System.out.println("Opción no válida, intenta de nuevo.");
                    }
                } catch (EmptyQueryException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (DocumentNotFoundException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (IndexCorruptedException e) {
                    System.out.println("Error: " + e.getMessage());
                } catch (NumberFormatException e) {
                    System.out.println("Error: k debe ser un número entero.");
                } catch (IOException e) {
                    // Va al final porque es la más general de las de archivo.
                    System.out.println("Error al leer o escribir el archivo: " + e.getMessage());
                }
            }
        }
    }

    private static void printMenu() {
        System.out.println();
        System.out.println("===== PinSearch =====");
        System.out.println("1. Cargar CSV");
        System.out.println("2. Buscar");
        System.out.println("3. Sugerir");
        System.out.println("4. Quitar documento");
        System.out.println("5. Guardar índice");
        System.out.println("6. Cargar índice");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }
}
