package principal;

import java.time.LocalDate;

public class Entrenamiento {

	private LocalDate fecha;
	private String nomEj;
	private int reps;
	
	public Entrenamiento(LocalDate fecha, String nomEj, int reps) {
		super();
		this.fecha = fecha;
		this.nomEj = nomEj;
		this.reps = reps;
	}

	public LocalDate getFecha() {
		return fecha;
	}

	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}

	public String getNomEj() {
		return nomEj;
	}

	public void setNomEj(String nomEj) {
		this.nomEj = nomEj;
	}

	public int getReps() {
		return reps;
	}

	public void setReps(int reps) {
		this.reps = reps;
	}

	@Override
	public String toString() {
		return "Entrenamiento [fecha=" + fecha + ", nomEj=" + nomEj + ", reps=" + reps + "]";
	}
	
}