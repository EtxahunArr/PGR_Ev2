package principal;

public class Mago extends Personaje{

	private int hechizos;
	private Ataque ataque;
	
	public Mago(String nombre, int nivel, int puntosVida, int hechizos, Ataque ataque) {
		super(nombre, nivel, puntosVida);
		this.hechizos = hechizos;
		this.ataque = ataque;
	}
	
	public void meditar(int sumaHechizos) {
		hechizos+=sumaHechizos;
	}
	
	@Override
	public void play() {
		if(hechizos>0) {
			hechizos--;
			System.out.println(ataque);
		} else {
			System.out.println("No tienes hechizos, medita para recuperarlos");
		}
	}
	
	@Override
	public String presentarse() {
		return super.presentarse()+
				"\nHechizos: "+hechizos+
				"\nAtaque: "+ataque;
	}
}
