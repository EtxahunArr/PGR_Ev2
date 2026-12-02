package modelo;

public class Personaje {
	
	private String nombre;
	private int nivel;
	private int puntosVida;
	private static int numPjs=0;
	
	public Personaje(String nombre, int nivel, int puntosVida) {
		super();
		this.nombre = nombre;
		this.nivel = nivel;
		this.puntosVida = puntosVida;
		numPjs++;
	}
	
	public static int getNumPjs() {
		return numPjs;
	}
	
	public String presentarse() {
		return "Nombre: "+nombre+
				"\nNivel: "+nivel+
				"\nPVs: "+puntosVida;
	}
	
	public void play() {
		
	}
	
	public void recibirDanio(int dmg) {
		puntosVida-=dmg;
	}
	
	public void pj() {
		System.out.println("Solo PJ");
	}
	
}