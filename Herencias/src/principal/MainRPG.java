package principal;

public class MainRPG {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Personaje[] pj=new Personaje[3];
		pj[0] = new Mago("Pepe", 15, 30, 5, Ataque.FUEGO);
		pj[1] = new Soldado("Paco", 15, 30, Arma.ESPADA_LARGA, 5);
		pj[2] = new Campesino("Pedro", 15, 30, "Azada", 10);
		
		for(int i=0; i<pj.length; i++) {
			System.out.println(pj[i].presentarse());
			pj[i].play();
			pj[i].recibirDanio(20);
			System.out.println(pj[i].presentarse());
			System.out.println();
		}
		
	}
}