# PinSearch

Motor de búsqueda de pins (Parte A + Parte B).

## Paquetes

- `model` – Document, FieldType, SearchResult (A)
- `engine` – SearchEngine (A)
- `index` – InvertedIndex (A), Trie (B)
- `ranking` – Scorer, TfIdfScorer (A)
- `text` – Tokenizer, SimpleTokenizer, StopwordFilter, StopwordList (B)
- `io` – CsvDocumentLoader, IndexStorage (B)
- `exception` – DocumentNotFoundException (A), EmptyQueryException, IndexCorruptedException (B)
- `tests` – tests1 (A)

## Cómo correrlo

Desde esta carpeta (para que encuentre `data/pins.csv`):

```
javac -encoding UTF-8 -d bin src/com/pinsearch/*.java src/com/pinsearch/*/*.java src/tests/*.java
java -cp bin com.pinsearch.Main
java -cp bin tests.tests1
```

También abre directo en VS Code o Eclipse.
