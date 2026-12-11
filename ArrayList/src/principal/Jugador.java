package principal;

public class Jugador {
	
	private String nombre;
	private int edad;
	private int pts;
	
	public Jugador(String nombre, int edad, int pts) {
		super();
		this.nombre = nombre;
		this.edad = edad;
		this.pts = pts;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public int getPts() {
		return pts;
	}

	public void setPts(int pts) {
		this.pts = pts;
	}

	@Override
	public String toString() {
		return "\n   Jugador [nombre=" + nombre + ", edad=" + edad + ", pts=" + pts + "]";
	}
	
	public void sumarPuntos(int masPts) {
		this.pts+=masPts;
	}
	
	
}