package repositorio1al16;

public class N15calcularvalordeunaSerie {
	
	
    public static int serie(int n) { //declara un metodo estatico llamado serie que es recursivo porque dentro de sí mismo se vuelve a llamar (serie(n - 1)).
    	//que recibe un entero n como parametro
    	//devuelve el entero n como parámetro
    	//el int lo devuelve como resultado
    	
        if (n == 0) return 0; // Condición base: cuando n llega a 0, detenemos la recursión y devuelve 0
       
        return n + serie(n - 1); //Si n no es 0, entonces el método se llama a sí mismo con n - 1.
        // En cada llamada, se va sumando el valor actual de n con el resultado de la siguiente llamada.
    }
	
	public static void main(String[] args) { //Estructura de lectura del codigo java
		
		int numero = 8; //definimos el numero que se quiere cacular la suma de la serie 
        int resultado = serie(numero); // Llamamos al método recursivo
        System.out.println("La suma de la serie desde " + numero + " hasta 0 es: " + resultado); //imprime el resultado de la suma de la serie
	}

}
