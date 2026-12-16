package principal;

import java.time.LocalDate;
import java.util.*;

public class MainHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String,Alumno> as=new HashMap<String,Alumno>();
		
		Alumno a1=new Alumno(1, "a", LocalDate.parse("1212-12-12"), true);
		Alumno a2=new Alumno(2, "b", LocalDate.parse("1212-12-12"), true);

		as.put("1", a1);
		as.put("2", a2);
		
		Iterator<Map.Entry<String,Alumno>> itAs=as.entrySet().iterator();
		
		while (itAs.hasNext()) {
			Map.Entry<String,Alumno> pareja=itAs.next();
			String nif=pareja.getKey();
			Alumno a=pareja.getValue();
			
			a.setNif(a.getNif()+2);
			
			System.out.println(pareja);
		}
	}
}