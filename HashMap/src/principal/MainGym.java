package principal;

import java.time.LocalDate;

public class MainGym {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Cliente c1=new Cliente("1","a",LocalDate.parse("1111-11-11"));
		
		c1.agregarEntrenamiento(new Entrenamiento(LocalDate.parse("1111-11-11"),"a",10));
		c1.agregarEntrenamiento(new Entrenamiento(LocalDate.parse("1112-11-11"),"b",11));
		c1.agregarEntrenamiento(new Entrenamiento(LocalDate.parse("1113-11-11"),"c",12));
		
		c1.visualizar();
		System.out.println();
		c1.sumarDiaEnt();
		System.out.println();
		c1.visualizar();
		
		System.out.println(c1.getEntCliH().containsKey("WOD-104"));
		
	}
}
normalkuntza@tartanga.eus
zubieta