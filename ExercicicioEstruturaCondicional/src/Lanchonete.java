import java.util.Scanner;

public class Lanchonete {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int quantidade, codigo;
		double pedidoTotal = 0.0;
		
		System.out.println(
				  "-----------------Lanchonete----------------\n"
				+ "--------Codigo------Nome--------Preco------\n"
				+ "-----------1------Xburgue------R$4,00------\n"
				+ "-----------2------Xsalada------R$4,50------\n"
				+ "-----------3-------Xbacon------R$5,00------\n"
				+ "-----------4----MistoQuente----R$2,00------\n"
				+ "-----------5----Refrigerante---R$1,50------\n");
		
		System.out.print("Insira o codigo do item: ");
		codigo = sc.nextInt();
		System.out.print("Insira a quantidade desejada: ");
		quantidade = sc.nextInt();
		
		switch (codigo) {
		case 1:
			pedidoTotal = quantidade * 4.0;
			break;
		case 2:
			pedidoTotal = quantidade * 4.5;
			break;
		case 3: 
			pedidoTotal = quantidade * 5.0;
			break;
		case 4:
			pedidoTotal = quantidade * 2.0;
			break;
		case 5:
			pedidoTotal = quantidade * 1.5;
			break;
		default:
			System.out.println("Esse item nao existe em nosso cardapio.");
			break;
		}
		
		if (codigo >= 1 && codigo <= 5) {
			System.out.printf("Valor total: R$ %.2f%n", pedidoTotal);
		}
		
		sc.close();
	}
}