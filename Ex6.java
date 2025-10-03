import java.util.Scanner;



public class Ex6 {



	public static void main(String[] args) {
		
		while (true){
		
		System.out.println("Floresta misteriosa\n");

		

		Scanner a = new Scanner(System.in);

		System.out.println("informe o caminho que quer seguir : \n 1 - Norte \n 2 - Sul \n 3 - leste\n 4- Oeste ");

		if (a.hasNext()) {

			int escolha = a.nextInt();

			

			if(escolha == 1) {

				System.out.println("vc encontrou o rio escolha uma das op 1- atravessar 2- onde ta a ponte :");

				int rio = a.nextInt();

				if(rio == 1) {

					System.out.println("perde");
					break;
				}else if (rio == 2) {

					System.out.println("ganha");
					break;

				}else {

					System.out.println("digite uma opção valida");
					break;

				}

				

			}else if (escolha == 2) {

				System.out.println("caiu em um pantano e perdeu!");
				break;

			}else if(escolha == 3) {

				System.out.println("vc encontrou uma cabana escolha uma das op 1-entrar 2- ignorar :");

				int cabana = a.nextInt();

				if(cabana == 1) {

					System.out.println("vence");
					break;

				}else if(cabana == 2) {

					System.out.println("perde");
					break;

				}else {

					System.out.println("digite opção valida");
					break;
				}

			}if(escolha == 4) {

				System.out.println("vc encontrou uma caverna escolha uma das op 1-acender tocha 2-voltar correndo :");

				int caverna = a.nextInt();

				if(caverna == 1) {

					System.out.println("perde");
					break;

				}else if (caverna == 2) {

					System.out.println("volte correndo");
					a.nextLine();
				}

			}
		}
	  }
	}
}