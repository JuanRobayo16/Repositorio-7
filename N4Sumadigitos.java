package repositorio1al16;

public class N4Sumadigitos {

	public static void main(String[] args) {
		
		
        int numero = 1234; // Se define un número para calcular la suma de sus dígitos
        int resultado = sumaDigitos(numero); // Se llama al método sumaDigitos para procesar el número
        System.out.println("La suma de los dígitos de " + numero + " es: " + resultado);  // Se imprime el resultado en consola
    }

	
    public static int sumaDigitos(int n) {  // Se imprime el resultado en consola
        if (n == 0) return 0;  // Caso base: si el número llega a 0, se devuelve 0 (no hay más dígitos que sumar)
        return n % 10 + sumaDigitos(n / 10); // Se obtiene el último dígito con n % 10 y se suma con el resto del número (n / 10)
	}

}
