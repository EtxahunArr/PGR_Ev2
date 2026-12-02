package principal;

import modelo.*;

public class pruebas {
	
	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Mago m=new Mago("Pepe", 15, 30, 5, Ataque.FUEGO);
		Soldado s=new Soldado("Paco", 15, 30, "Espada larga", 5);
		Campesino c=new Campesino("Pedro", 15, 30, "Azada", 10);
		
		int dmg=23;
		
		System.out.println(m.presentarse());
		System.out.println();
		System.out.println(s.presentarse());
		System.out.println();
		System.out.println(c.presentarse());
		System.out.println();
		
		m.meditar(3);;
		System.out.println();
		s.recibirDanio(dmg);
		System.out.println();
		c.venderCosecha();;
		System.out.println();
		
		System.out.println(m.presentarse());
		System.out.println();
		System.out.println(s.presentarse());
		System.out.println();
		System.out.println(c.presentarse());
		System.out.println();
		
		
	}
}