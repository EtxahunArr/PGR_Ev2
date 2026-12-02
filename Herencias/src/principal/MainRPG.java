package principal;

import java.util.ArrayList;

import modelo.*;

public class MainRPG {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Personaje[] pj=new Personaje[3];
		pj[0] = new Mago("Pepe", 15, 30, 5, Ataque.FUEGO);
		pj[1] = new Soldado("Paco", 15, 30, "Espada larga", 5);
		pj[2] = new Campesino("Pedro", 15, 30, "Azada", 10);
		
		for(int i=0; i<pj.length; i++) {
			System.out.println(pj[i].presentarse());
			pj[i].play();
			pj[i].recibirDanio(20);
			System.out.println(pj[i].presentarse());
			System.out.println();
		}
		
		Personaje s=new Soldado("asd", 15, 30, "Espada larga", 5);
		
		s.play();
		s.pj();
		//s.sl(); MAL, hay que castear
		((Soldado)s).sl();
		
		System.out.println(s instanceof Soldado);
		
		for(int i=0; i<pj.length; i++) {
			if(pj[i] instanceof Campesino) {
				System.out.println();
				System.out.println(pj[i].presentarse());
			}
		}
		
		System.out.println(Personaje.getNumPjs());
		
		ArrayList<Personaje> pjAL=new ArrayList<Personaje>();
		
		for(int i=0; i<4; i++) {
			pjAL.add(new Campesino("Pedro"+i, 15, 30, "Azada", 10));
		}
		
		pjAL.remove(1);
		
		for(int i=0; i<pjAL.size(); i++) {
			if(pjAL.get(i)!=null) {
				System.out.println(pjAL.get(i).presentarse());
			} else {
				System.out.println("Es null");
			}
		}
	}
}
