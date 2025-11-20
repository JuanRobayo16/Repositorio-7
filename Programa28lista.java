package Programas; // Indica que esta clase pertenece al paquete "Programas".
import java.util.List;  // Importa la clase List para manejar colecciones de cadenas.
import java.util.StringJoiner; // Importa la clase StringJoiner, útil para unir cadenas con separadores.

public class Programa28lista { //Declara el sitio de trabajo del codigo publico

	//Metodo para concatenar cadenas
	 public static String concatenarCadenas(List<String> cadenas, String delimitador) { // Recibe una lista de cadenas y un delimitador (por ejemplo, espacio, coma, guion, etc.).
	        StringJoiner joiner = new StringJoiner(delimitador);   // Crea un objeto StringJoiner que usará el delimitador para unir las cadenas.
	       
	        for (String cadena : cadenas) joiner.add(cadena); // Recorre cada cadena de la lista.
	        												// Agrega la cadena actual al StringJoiner, separándola con el delimitador indicado.
	        												
	        return joiner.toString();  // Devuelve la cadena resultante con todas las palabras unidas.

	    }

	public static void main(String[] args) {      // MÉTODO PRINCIPAL: punto de inicio del programa.
		   System.out.println(concatenarCadenas(List.of("Java", "es", "genial"), " ")); // Llama al método concatenarCadenas con una lista de palabras y un espacio como delimitador.
	        // El resultado será: "Java es genial"
	}

}
