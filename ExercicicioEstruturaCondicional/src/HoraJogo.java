import java.util.Scanner;


public class HoraJogo {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		int horaInicio, horaFim, total;
		
		System.out.println("Insira a hora de inicio do Jogo: ");
		horaInicio = sc.nextInt();
		System.out.println("Insira a hora de final do Jogo: ");
		horaFim = sc.nextInt();
		
		if (horaInicio < horaFim) {
			total = horaFim - horaInicio;
		} else {
			total = 24 - horaInicio + horaFim;
		}
		
		System.out.println("O jogo durou: "+ total +" Hr");
		
		sc.close();
	}
	
	
}
