package principal;

import java.time.LocalDate;
import java.util.*;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		ArrayList<Alumno> alumnos=new ArrayList<Alumno>();
		String opcion;
		
		alumnos.add(new Alumno("nif1", "nom1", null, Ciclo.DAM, true));
		alumnos.add(new Alumno("nif1", "nom1", null, Ciclo.DAW, true));
		alumnos.add(new Alumno("nif2", "nom1", null, Ciclo.DAW, true));
		
		System.out.println("*******************************");
		System.out.println("MENU");
		System.out.println("A. Matricular alumno/s");
		System.out.println("B. ");
		System.out.println("C. ");
		System.out.println("D. ");
		System.out.println("E. ");
		System.out.println("F. Dar de baja");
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
			darBaja(sc, alumnos);
			break;
		
		case "G","g":
			System.out.println("Saliendo...");
			break;
		
		default:
			System.out.println("No existe esa opcion");
			break;
		
		}		
		


		
	}
	
	public static void matricular(Scanner sc, ArrayList<Alumno> alumnos) {
		System.out.println("Introduce NIF");
		String nif= sc.nextLine();
		boolean dam=false;
		boolean daw=false;
		
		for(int i=0; i<alumnos.size(); i++) {
			
		}
	}
	
	public static void darBaja(Scanner sc, ArrayList<Alumno> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("No hay alumnos");
			return;
		}
		
		System.out.println("Introduzca NIF");
		String nif=sc.nextLine();
		boolean encontrado=false;
		ListIterator<Alumno> itAlumnos=alumnos.listIterator();
		
		while(itAlumnos.hasNext()) {
			Alumno alumno= itAlumnos.next();
			if (alumno.getNif().equalsIgnoreCase(nif)) {
				encontrado=true;
				itAlumnos.remove();
			}
		}
		
		if(!encontrado) {
			System.out.println("No existe ese alumno");
			return;
		}

	}
	
}