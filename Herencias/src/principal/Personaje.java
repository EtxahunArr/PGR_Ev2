package principal;

public class Personaje {
	
	private String nombre;
	private int nivel;
	private int puntosVida;
	
	public Personaje(String nombre, int nivel, int puntosVida) {
		super();
		this.nombre = nombre;
		this.nivel = nivel;
		this.puntosVida = puntosVida;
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
	
	
}