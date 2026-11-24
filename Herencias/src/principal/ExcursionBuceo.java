package principal;

public class ExcursionBuceo extends Excursion {

	private boolean certificado;
	private double profMax;
	private boolean alquilar;
	
	public ExcursionBuceo(String codigo, Destino destino, int numeroParticipantes, double distanciaRecorrida,
			double duracion, boolean certificado, double profMax, boolean alquilar) {
		super(codigo, destino, numeroParticipantes, distanciaRecorrida, duracion);
		this.certificado = certificado;
		this.profMax = profMax;
		this.alquilar = alquilar;
	}

	public boolean isCertificado() {
		return certificado;
	}

	public void setCertificado(boolean certificado) {
		this.certificado = certificado;
	}

	public double getProfMax() {
		return profMax;
	}

	public void setProfMax(double profMax) {
		this.profMax = profMax;
	}

	public boolean isAlquilar() {
		return alquilar;
	}

	public void setAlquilar(boolean alquilar) {
		this.alquilar = alquilar;
	}

	@Override
	public String toString() {
		return super.toString()+"\nExcursionBuceo [certificado="+certificado+", profMax="+profMax+", alquilar="+alquilar+"]";
	}
	
	@Override
	public double calcularPrecio() {
		if(isAlquilar()) {
			return super.calcularPrecio()+100*super.getNumeroParticipantes();
		} else {
			return super.calcularPrecio();
		}
	}
	
	
}
