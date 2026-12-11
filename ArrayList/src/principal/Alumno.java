package principal;

import java.time.LocalDate;

public class Alumno implements Comparable<Alumno> {

	private String nif;
	private String nombre;
	private LocalDate fNac;
	private Ciclo ciclo;
	private boolean repetidor;
	
	public Alumno(String dni, String nombre, LocalDate fNac, Ciclo ciclo, boolean repetidor) {
		super();
		this.nif = dni;
		this.nombre = nombre;
		this.fNac = fNac;
		this.ciclo = ciclo;
		this.repetidor = repetidor;
	}

	public String getNif() {
		return nif;
	}

	public void setNif(String nif) {
		this.nif = nif;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public LocalDate getfNac() {
		return fNac;
	}

	public void setfNac(LocalDate fNac) {
		this.fNac = fNac;
	}

	public Ciclo getCiclo() {
		return ciclo;
	}

	public void setCiclo(Ciclo ciclo) {
		this.ciclo = ciclo;
	}

	public boolean isRepetidor() {
		return repetidor;
	}

	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fNac=" + fNac + ", ciclo=" + ciclo + ", repetidor="
				+ repetidor + "]";
	}

	@Override
	public int compareTo(Alumno o) {
		// TODO Auto-generated method stub
		int resultado = this.fNac.compareTo(o.fNac);

	    if (resultado == 0) {
	        return this.nombre.compareToIgnoreCase(o.nombre);
	    }

	    return resultado;
	}
	
	
	
}
