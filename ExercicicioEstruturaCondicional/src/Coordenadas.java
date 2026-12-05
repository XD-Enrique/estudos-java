import java.util.Scanner;

public class Coordenadas {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double eixoX, eixoY;
		
		System.out.println("Insira o Valor do Eixo X: ");
		eixoX = sc.nextDouble();
		System.out.println("Insira o valor do Eixo Y: ");
		eixoY = sc.nextDouble();
		
		if (eixoX == 0.0 && eixoY == 0.0) {
			System.out.println("Localizacao: Ponto de Origem.");
		} else if (eixoX == 0.0) {
			System.out.println("Localizacao: Eixo Y.");
		} else if (eixoY == 0.0) {
			System.out.println("Localizacao: Eixo X.");
		} else if (eixoX > 0.0 && eixoY > 0.0) {
			System.out.println("Localizacao: Quadrante 1.");
		} else if (eixoX < 0.0 && eixoY < 0.0) {
			System.out.println("Localizacao: Quadrante 3.");
		} else if (eixoX < 0.0 && eixoY > 0.0) {
			System.out.println("Localizacao: Quadrante 2.");
		} else {
			System.out.println("Localizacao: Quadrante 4.");
		}
		
		sc.close();
	}
	
}
