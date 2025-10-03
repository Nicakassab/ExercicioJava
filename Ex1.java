import java.util.Scanner;

public class Ex1 {

	public static void main(String[] args) {
		
		 Scanner a = new Scanner(System.in);
		 System.out.println("digite um valor : ");
		 int nun = a.nextInt();
		 
		 
		 if(nun % 2 == 0){
			 
			 System.out.println("PAR");
			 
		 }else {
			 System.out.println("IMPAR");
		 }
	}

}
