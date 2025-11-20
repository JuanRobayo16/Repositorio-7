package sem6.U1;

public class Punto7y8 {

	public static void main(String[] args) {
		// === PROBLEMA 7 ===
        int a = 2, b = 4, c = -3, d = 8, y;

        System.out.println("PROBLEMA 7");

        if (((4 * (7 % b + 6) + a * c) + c % 6) != 0) 
            y = (3 % b - 5) / ((4 * (7 % b + 6) + a * c) + c % 6); 
        else y = 0;
        System.out.println("5a) y = " + y);
        
        if (a != 0) 
            y = (c * d + 5 % b) % (7 * a + 8) + 3 % c / a; 
        else y = 0;
        System.out.println("5b) y = " + y);

        
        if ((c + b % 5) != 0 && (a * c) != 0) 
            y = (4 % a - 3 * ((b % 5 + 8) / (c + b % 5))) / (a * c); 
        else y = 0;
        System.out.println("5c) y = " + y);

        
        a = -1; b = 3; c = 7; d = -4;
        System.out.println("PROBLEMA 8");

       
        if ((7 * a + b % 4) != 0 && (a % 3) != 0) 
            y = ((a - (c * d + 2) % 5) * 6) / (7 * a + b % 4) + 7 / (a % 3); 
        else y = 0;
        System.out.println("6a) y = " + y);

        // 6b
        if ((4 * (d % 5)) != 0 && (7 % c) != 0) 
            y = (d % (a + 3) - 7 % c) / (4 * (d % 5)) + (b + 9 * a) / (7 % c); 
        else y = 0;
        System.out.println("6b) y = " + y);

        // 6c
        if ((4 % (c + 2 * b)) != 0 && (b + c * d) != 0) 
            y = (5 * c + 9 % c - 7) / (4 % (c + 2 * b)) / (b + c * d) + (b - 3 * a) / 2; 
        else y = 0;
        System.out.println("6c) y = " + y);

	}

}
