package tallerOct;

public class OptimizadorRutas {
	
	private int[][] distancias; // matriz de distancias entre ubicaciones
    private String[] ubicaciones;
    
    public OptimizadorRutas(String[] ubicaciones, int[][] distancias) {
        this.ubicaciones = ubicaciones;
        this.distancias = distancias;
    }
    
    public void mostrarDistancias() {
        System.out.println("MATRIZ DE DISTANCIAS");
        for (int i = 0; i < ubicaciones.length; i++) {
            for (int j = 0; j < ubicaciones.length; j++) {
                System.out.print(distancias[i][j] + " ");
            }
            System.out.println(" <- " + ubicaciones[i]);
        }
    }
    
    public int obtenerDistancia(int origen, int destino) {
        return distancias[origen][destino];
    }

	public static void main(String[] args) {
String[] lugares = {"Centro", "Norte", "Sur"};
        
        // Matriz de distancias (en km)
        int[][] distancias = {
            {0, 10, 15},  // Centro a: Centro, Norte, Sur
            {10, 0, 20},  // Norte a: Centro, Norte, Sur
            {15, 20, 0}   // Sur a: Centro, Norte, Sur
        };
        
        OptimizadorRutas rutas = new OptimizadorRutas(lugares, distancias);
        
        rutas.mostrarDistancias();
        
        System.out.println("\nDistancia Centro-Norte: " + rutas.obtenerDistancia(0, 1) + " km");
        System.out.println("Distancia Centro-Sur: " + rutas.obtenerDistancia(0, 2) + " km");

	}

}
