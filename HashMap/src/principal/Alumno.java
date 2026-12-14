package principal;

import java.time.LocalDate;

public class Alumno {

	private String nif;
	private String nombre;
	private LocalDate fNac;
	private boolean repetidor;
	
	public Alumno(String dni, String nombre, LocalDate fNac, boolean repetidor) {
		super();
		this.nif = dni;
		this.nombre = nombre;
		this.fNac = fNac;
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

	public boolean isRepetidor() {
		return repetidor;
	}

	public void setRepetidor(boolean repetidor) {
		this.repetidor = repetidor;
	}

	@Override
	public String toString() {
		return "Alumno [nif=" + nif + ", nombre=" + nombre + ", fNac=" + fNac + ", repetidor="
				+ repetidor + "]";
	}
	
	
	
}