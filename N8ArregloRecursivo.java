package repositorio1al10;

public class N8ArregloRecursivo {

	public static void main(String[] args) {
		
		int[] arreglo = {2, 4, 6, 8, 10}; // Creamos un arreglo de ejemplo
        int numero = 6; // Número que queremos buscar
        boolean encontrado = buscar(arreglo, numero, 0); // Llamamos al método recursivo desde el índice 0

        // Mostramos el resultado en consola
        if (encontrado) {
            System.out.println("El número " + numero + " está en el arreglo.");
        } else {
            System.out.println("El número " + numero + " no está en el arreglo.");
        }
    }
       public static boolean buscar(int[] arr, int n, int index) { // Método recursivo para buscar un número en el arreglo
        if (index == arr.length) return false; // Caso base: si llegamos al final del arreglo, no se encontró
        if (arr[index] == n) return true; // Si el número en la posición actual coincide, lo encontramos
        return buscar(arr, n, index + 1); // Caso recursivo: seguir buscando en el siguiente índice

	}

}
