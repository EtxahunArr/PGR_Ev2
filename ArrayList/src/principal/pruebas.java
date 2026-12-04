package principal;

import java.time.LocalDate;
import java.util.Scanner;

public class pruebas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);

		System.out.println("Fecha nacimiento (AAAA-MM-DD): ");
		LocalDate fecha = LocalDate.parse(sc.nextLine());
		int anio=LocalDate.now().getYear();
		System.out.println(anio);
		
	}
}
