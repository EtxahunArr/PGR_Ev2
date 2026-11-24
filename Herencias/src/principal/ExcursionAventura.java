package principal;

public class ExcursionAventura extends Excursion{

	private Dificultad dificultad;

	public ExcursionAventura(String codigo, Destino destino, int numeroParticipantes, double distanciaRecorrida,
			double duracion, Dificultad dificultad) {
		super(codigo, destino, numeroParticipantes, distanciaRecorrida, duracion);
		this.dificultad = dificultad;
	}

	public Dificultad getDificultad() {
		return dificultad;
	}

	public void setDificultad(Dificultad dificultad) {
		this.dificultad = dificultad;
	}

	@Override
	public String toString() {
		return super.toString()+"\nExcursionAventura [dificultad=" + dificultad + "]";
	}
	
	@Override
	public double calcularPrecio() {
		switch(this.dificultad) {
		case BAJO:
			return super.calcularPrecio();
		case MEDIO:
			return super.calcularPrecio()+150;
		case EXTREMO:
			return super.calcularPrecio()+300;
		default:
			return super.calcularPrecio();			
		}
	}
}