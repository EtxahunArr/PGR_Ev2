package principal;

public class Campesino extends Personaje{

	private String herramienta;
	private int cosechaRecolectada;
	
	public Campesino(String nombre, int nivel, int puntosVida, String herramienta, int cosechaRecolectada) {
		super(nombre, nivel, puntosVida);
		this.herramienta = herramienta;
		this.cosechaRecolectada = cosechaRecolectada;
	}
	
	@Override
	public void play() {
		if(herramienta.equalsIgnoreCase("azada")) {
			cosechaRecolectada+=5;
		} else if (herramienta.equalsIgnoreCase("hoz")) {
			cosechaRecolectada+=3;
		} else {
			System.out.println("No tienes herramienta para cosechar");
		}
	}
	
	public void venderCosecha() {
		System.out.println("Has ganado "+(cosechaRecolectada*100)+" monedas");
		cosechaRecolectada=0;
	}
	
	@Override
	public String presentarse() {
		return super.presentarse()+
				"\nHerramienta: "+herramienta+
				"\nCosecha recolectada: "+cosechaRecolectada;
	}
	
}
