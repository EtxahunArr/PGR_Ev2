package principal;

import java.time.LocalDate;
import java.util.*;

public class pruebas {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc=new Scanner(System.in);
		
		ArrayList<Alumno> alumnos=new ArrayList<Alumno>();
		
		LocalDate date1 = LocalDate.parse("2000-01-01");
		LocalDate date2 = LocalDate.parse("2000-01-02");
		LocalDate date3 = LocalDate.parse("2000-01-03");
		
		alumnos.add(new Alumno("2", "nom1", date2, Ciclo.DAM, true));
		alumnos.add(new Alumno("1", "nom1", date1, Ciclo.DAW, false));
		alumnos.add(new Alumno("3", "nom1", date3, Ciclo.DAW, true));
		
		Collections.sort(alumnos);
		
		for(Alumno a:alumnos) {
			System.out.println(a.toString());
		}
		
	}
}
