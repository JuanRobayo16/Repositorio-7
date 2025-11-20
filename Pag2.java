package sem6.U1;

import java.util.Scanner;

public class Pag2 {

	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		int a=0, b=0, division;
		try {
			System.out.println("Ingrese un numero entero");
			a = sc.nextInt();
			
			System.out.println("Dame un segundo entero");
			b = sc.nextInt();
			division = a/b;
		}catch (Exception e) {
			System.out.println("Ocurrio un error en la ejecución");
			System.out.println(e.toString());
		}
		System.out.println("Se siguio con la ejecución");
	}

}
