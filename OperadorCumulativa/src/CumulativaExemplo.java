import java.util.Scanner;

public class CumulativaExemplo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int minutos;
		double conta = 50.00;
		
		System.out.println("Insira os minutos excedentes: ");
		minutos = sc.nextInt();
		
		if (minutos > 50.0) {
			conta += (minutos - 100 ) * 2.0;
		}
		
		System.out.printf("TOTAL A PAGAR: R$ %.2f%n", conta);
		
		sc.close();
	}
	
}
