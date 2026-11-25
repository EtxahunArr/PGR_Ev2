package principal;

public class Soldado extends Personaje{

	private Arma arma;
	private int armadura;
	
	public Soldado(String nombre, int nivel, int puntosVida, Arma arma, int armadura) {
		super(nombre, nivel, puntosVida);
		this.arma = arma;
		this.armadura = armadura;
	}
	
	@Override
	public void play() {
		switch(arma) {
		
		case LANZA:
			System.out.println("5 de daño");
			break;
		case ESPADA_LARGA:
			System.out.println("6 de daño");
			break;
		default:
			System.out.println("No tienes arma, no puedes atacar");
			break;
		}
	}
	
	@Override
	public void recibirDanio(int dmg) {
		dmg-=armadura;
		
		if (dmg<0) {
			dmg=0;
		}
		
		super.recibirDanio(dmg);
	}
	
	@Override
	public String presentarse() {
		return super.presentarse()+
				"\nArma: "+arma+
				"\nArmadura: "+armadura;
	}
}
