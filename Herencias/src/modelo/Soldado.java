package modelo;

public class Soldado extends Personaje{

	private String arma;
	private int armadura;
	
	public Soldado(String nombre, int nivel, int puntosVida, String arma, int armadura) {
		super(nombre, nivel, puntosVida);
		this.arma = arma;
		this.armadura = armadura;
	}
	
	@Override
	public void play() {
		switch(arma) {
		
		case "Lanza":
			System.out.println("5 de daño");
			break;
		case "Espada larga":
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
	
	public void sl() {
		System.out.println("Soldado");
	}
}
