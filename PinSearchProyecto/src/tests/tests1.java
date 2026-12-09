package tests;
import com.pinsearch.model.*;
import java.util.Arrays;
import com.pinsearch.exception.*;
import java.util.*;
import com.pinsearch.index.*;
import com.pinsearch.ranking.*;


public class tests1 {
	 public static void main(String[] args) {
	      
		// SearchResult: orden y desempate
		 Document d1 = new Document("1", "Sala minimalista", "x", null);
		 Document d2 = new Document("2", "Receta de pan casero", "x", null);
		 Document d3 = new Document("3", "Sala con plantas", "x", null);
	
		 List<SearchResult<Document>> lista = new ArrayList<>();
		 lista.add(new SearchResult<>(d3, 5.50));
		 lista.add(new SearchResult<>(d2, 8.32));
		 lista.add(new SearchResult<>(d1, 5.50));
		 Collections.sort(lista);
		 System.out.println(lista);   // [2 -> 8.32, 1 -> 5.5, 3 -> 5.5]
	
		 // DocumentNotFoundException
		 try {
		     throw new DocumentNotFoundException("99");
		 } catch (DocumentNotFoundException e) {
		     System.out.println(e.getMessage());   // No existe el documento: 99
		 }
		 
		 InvertedIndex<Document> index = new InvertedIndex<>();

		 Map<String, Double> w1 = new HashMap<>();
		 w1.put("sala", 6.0);
		 w1.put("minimalista", 5.0);
		 index.add(d1, w1);

		 Map<String, Double> w2 = new HashMap<>();
		 w2.put("pan", 6.0);
		 index.add(d2, w2);

		 Map<String, Double> w3 = new HashMap<>();
		 w3.put("sala", 6.0);
		 index.add(d3, w3);

		 System.out.println(index.docFreq("sala"));   // 2
		 System.out.println(index.size());            // 3
		 try {
		     index.remove("2");
		 } catch (DocumentNotFoundException e) {
		     System.out.println(index.terms());      // No existe el documento: 99
		 }
		 
		 Scorer scorer = new TfIdfScorer();
		 System.out.println(scorer.score(6.0, 2, 3));   // ≈ 5.4977
		 System.out.println(scorer.score(5.0, 1, 3));   // ≈ 6.9315
		 
	}
}
