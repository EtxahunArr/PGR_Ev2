package principal;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		ArrayList<Alumno> alumno=new ArrayList<Alumno>();
		String opcion;
		
		System.out.println("*******************************");
		System.out.println("MENU");
		System.out.println("A. Matricular alumno/s");
		System.out.println("B. ");
		System.out.println("C. ");
		System.out.println("D. ");
		System.out.println("E. ");
		System.out.println("F. ");
		System.out.println("G. Salir");
		System.out.println("*******************************");
		opcion=sc.nextLine();
		
		switch(opcion) {
		
		case "A","a":
			break;
		
		case "B","b":
			break;
		
		case "C","c":
			break;
		
		case "D","d":
			break;
		
		case "E","e":
			break;
		
		case "F","f":
			break;
		
		case "G","g":
			System.out.println("Saliendo...");
			break;
		
		default:
			System.out.println("No existe esa opcion");
			break;
		
		}
		
		
		
		
		
		
		
		
		
		
		System.out.println("Ciclo (DAM/DAW): ");
		Ciclo cicloEstudiado= Ciclo.valueOf(sc.nextLine().toUpperCase());
		
		System.out.println("Fecha nacimiento (AAAA-MM-DD): ");
		LocalDate fecha = LocalDate.parse(sc.nextLine());
		int anio=LocalDate.now().getYear();

		
	}
}