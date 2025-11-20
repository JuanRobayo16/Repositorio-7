package controlLec3;

import java.util.Scanner;
import java.util.Random;

public class Pag144 {

	public static void main(String[] args) {
		Scanner leer = new Scanner(System.in);
        Random aleatorio=new Random();

        int n, soles, x, aguilas, c;

        System.out.print("Número de lanzamientos: ");
        n=leer.nextInt();

        soles=0; aguilas=0; c=0;
        System.out.println ("Resultados: ");

        do {
            x=aleatorio.nextInt(2);
            if (x==1){
                System.out.println ("Sol");
                soles+=1;
            }
            else {
                System.out.println ("Águila");
                aguilas+=1;
            }
            c++;
        } while (c<n);
        
        System.out.printf ("%d Soles y %d Águilas \n",soles, aguilas);
	}

}
