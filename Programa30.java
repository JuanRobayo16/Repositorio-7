package Programas;

public class Programa30 {

	  // Método que elimina los espacios en blanco de una cadena
    public static String eliminarEspacios(String cadena) {
       
        return cadena.replaceAll("\\s+", "");  // replaceAll utiliza una expresión regular "\\s+" que busca uno o más espacios en blanco
        // y los reemplaza por una cadena vacía ("")
    }

    // Método principal que ejecuta el programa
	public static void main(String[] args) {
		
		 // Se llama al método eliminarEspacios con una cadena que contiene múltiples espacios
        // y se imprime el resultado sin espacios
        System.out.println(eliminarEspacios("Eliminar   espacios    en blanco"));

	}

}
