import java.util.Scanner;

public class Multiplos {

	public static void main(String[] args) {
	
		Scanner sc = new Scanner(System.in);
		
		int numA, numB;
		
		System.out.println("Insira o Inteiro A: ");
		numA = sc.nextInt();
		System.out.println("Insira o Inteiro B: ");
		numB = sc.nextInt();
		
		if (numA % numB == 0 || numB % numA == 0) {
			System.out.printf("%d e %d sao multiplos", numA, numB);
		} else {
			System.out.printf("%d e %d nao sao multiplos!", numA, numB);
		}
		
		sc.close();
	}
}
