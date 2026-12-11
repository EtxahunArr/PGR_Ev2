package principal;

import java.time.LocalDate;
import java.util.*;

public class PrincipalAlumnos {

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
			matricular(sc, alumnos);
			break;
		
		case "B","b":
			lista(alumnos);
			break;
		
		case "C","c":
			buscar(sc, alumnos);
			break;
		
		case "D","d":
			modificarAlumno(sc, alumnos);
			break;
		
		case "E","e":
			modificarDAW(sc, alumnos);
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
		boolean continuar=true;
		
		do {
			System.out.println("Introduce NIF");
			String nif= sc.nextLine();
			boolean dam=false;
			boolean daw=false;
			boolean cicloBien=false;
			Ciclo ciclo;
			
			for(int i=0; i<alumnos.size(); i++) {
				if(alumnos.get(i).getNif().equalsIgnoreCase(nif)) {
					if(alumnos.get(i).getCiclo()==Ciclo.DAM) {
						dam=true;
					}
					if(alumnos.get(i).getCiclo()==Ciclo.DAW) {
						daw=true;
					}
				}
			}
			
			if(dam&&daw) {
				System.out.println("Alumno ya introducido");
				break;
			}
			
			System.out.println("Introduce nombre");
			String nombre=sc.nextLine();
			
			System.out.println("Introduce fecha de nacimiento (AAAA-MM-DD)");
			LocalDate fNac=LocalDate.parse(sc.nextLine());
			
			do {
				System.out.println("Introduce ciclo (DAM/DAW)");
				ciclo=Ciclo.valueOf(sc.nextLine().toUpperCase());
				
				if(ciclo==Ciclo.DAM&&dam) {
					System.out.println("El alumno ya esta matriculado a DAM, ingrese otro ciclo");
					cicloBien=false;
				} else if(ciclo==Ciclo.DAW&&daw) {
					System.out.println("El alumno ya esta matriculado a DAW, ingrese otro ciclo");
					cicloBien=false;
				} else {
					cicloBien=true;
				}
			}while(!cicloBien);
			
			System.out.println("Es repetidor? (true/false)");
			boolean repetidor=Boolean.parseBoolean(sc.nextLine());
			
			alumnos.add(new Alumno(nif, nombre, fNac, ciclo, repetidor));
			System.out.println("Alumno matriculado");
			System.out.println("Desea ingresar mas alumnos? (true/false)");
			continuar=Boolean.parseBoolean(sc.nextLine());
			
		}while(continuar);
		
	}
	
	public static void lista(ArrayList<Alumno> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("No hay alumnos");
			return;
		}
		
		for(int i=0; i<alumnos.size(); i++) {
			System.out.println(alumnos.get(i).toString());
		}
	}
	
	public static void buscar(Scanner sc, ArrayList<Alumno> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("No hay alumnos");
			return;
		}
		
		boolean encontrado=false;
		
		System.out.println("Introduce NIF");
		String nif= sc.nextLine();
		
		for(int i=0; i<alumnos.size(); i++) {
			if(alumnos.get(i).getNif().equalsIgnoreCase(nif)) {
				System.out.println(alumnos.get(i).toString());				
				encontrado=true;
			}
		}
		
		if (!encontrado) {
			System.out.println("No existe el alumno");
		}
		
	}
	
	public static void modificarAlumno(Scanner sc, ArrayList<Alumno> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("No hay alumnos");
			return;
		}
		
		boolean encontrado=false;
		int pos1=0;
		int pos2=0;
		
		System.out.println("Introduce NIF");
		String nif= sc.nextLine();
		
		for(int i=0; i<alumnos.size(); i++) {
			if(alumnos.get(i).getNif().equalsIgnoreCase(nif)) {
				pos1=i;			
				encontrado=true;
				break;
			}
		}
		for(int i=0; i<alumnos.size(); i++) {
			if(alumnos.get(i).getNif().equalsIgnoreCase(nif)) {
				pos2=i;			
				encontrado=true;
			}
		}
		
		if (!encontrado) {
			System.out.println("No existe el alumno");
			return;
		}
		
		System.out.println("Introduce nuevo NIF");
		String nNif= sc.nextLine();
		
		System.out.println("Introduce nombre");
		String nNombre=sc.nextLine();
		
		System.out.println("Introduce fecha de nacimiento (AAAA-MM-DD)");
		LocalDate nFNac=LocalDate.parse(sc.nextLine());
		
		System.out.println("Es repetidor? (true/false)");
		boolean nRepetidor=Boolean.parseBoolean(sc.nextLine());
		
		alumnos.get(pos1).setNif(nNif);
		alumnos.get(pos1).setNombre(nNombre);
		alumnos.get(pos1).setfNac(nFNac);
		alumnos.get(pos1).setRepetidor(nRepetidor);

		alumnos.get(pos2).setNif(nNif);
		alumnos.get(pos2).setNombre(nNombre);
		alumnos.get(pos2).setfNac(nFNac);
		alumnos.get(pos2).setRepetidor(nRepetidor);
		
	}
	
	public static void modificarDAW(Scanner sc, ArrayList<Alumno> alumnos) {
		if (alumnos.isEmpty()) {
			System.out.println("No hay alumnos");
			return;
		}
		
		System.out.println("Introduce edad");
		int edad=Integer.parseInt(sc.nextLine());
		boolean encontrado=false;
		
		ListIterator<Alumno> itAlumno=alumnos.listIterator();
		
		while(itAlumno.hasNext()) {
			Alumno alumno=itAlumno.next();
			
			if((LocalDate.now().getYear()-alumno.getfNac().getYear()) == edad) {
				encontrado=true;
				boolean repetidor=alumno.isRepetidor();
				alumno.setRepetidor(!repetidor);
			}
		}
		
		if (!encontrado) {
			System.out.println("no existe");
			return;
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