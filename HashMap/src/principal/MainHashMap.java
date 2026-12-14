package principal;

import java.time.LocalDate;
import java.util.*;

public class MainHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		HashMap<String,Alumno> as=new HashMap<String,Alumno>();
		
		Alumno a1=new Alumno("1", "a", LocalDate.parse("1212-12-12"), true);
		Alumno a2=new Alumno("2", "b", LocalDate.parse("1212-12-12"), true);

		as.put(a1.getNif(), a1);
		as.put(a2.getNif(), a2);
		
		Iterator<HashMap.Entry<String,Alumno>> itAs=as.entrySet().iterator();
		
		while (itAs.hasNext()) {
			HashMap.Entry<String,Alumno> pareja=itAs.next();
			String nif=pareja.getKey();
			Alumno a=pareja.getValue();
			System.out.println(a);
		}
	}
}