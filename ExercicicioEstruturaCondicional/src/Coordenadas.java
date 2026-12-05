import java.util.Scanner;

public class Coordenadas {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		double eixoX, eixoY;
		
		System.out.println("Insira o Valor do Eixo X: ");
		eixoX = sc.nextDouble();
		System.out.println("Insira p valpr do Eixo Y: ");
		eixoY = sc.nextDouble();
		
		if (eixoX == 0 || eixoY == 0) {
			System.out.println("Um dos valores esta no ponto de origem.");
		} else if (eixoX > 0 & eixoY > 0) {
			System.out.println("Localização: Quandrante 2.");
		} else if (eixoX < 0 & eixoY < 0) {
			System.out.println("Loalização: Quadrante 3.");
		} else if (eixoX < 0 & eixoY > 0) {
			System.out.println("Localização: Quadrante 1.");
		} else {
			System.out.println("Localização: Quadrante 4.");
		}
		
		sc.close();
	}
	
}
