package repositorio1al16;

public class N6PotenciaDosMayor {

	public static void main(String[] args) {
		
		int numero = 77;  // Se define un número de prueba
        int potencia = mayorPotenciaDeDos(numero);  // Se llama al método mayorPotenciaDeDos para calcular la mayor potencia de 2 <= numero

        // Se muestra el resultado
        System.out.println("La mayor potencia de 2 menor o igual a " + numero + " es " + potencia);
    }

      public static int mayorPotenciaDeDos(int n) { // Método recursivo que calcula la mayor potencia de 2 menor o igual a n
        if (n < 2) return 1;  // Caso base: si el número es menor que 2, la mayor potencia de 2 que cabe es 1
        int mitad = mayorPotenciaDeDos(n / 2); // Llamada recursiva: se divide n entre 2 y se busca la mayor potencia en ese número más pequeño
       return mitad * 2; // Se multiplica por 2 para "reconstruir" la potencia de dos adecuada para n
		
	}

}
