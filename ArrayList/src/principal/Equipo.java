package principal;

import java.util.ArrayList;

public class Equipo {

	private String nomEq;
	private String nomVj;
	private ArrayList<Jugador> jugadores;
	
	public Equipo(String nomEq, String nomVj, ArrayList<Jugador> jugadores) {
		super();
		this.nomEq = nomEq;
		this.nomVj = nomVj;
		this.jugadores = jugadores;
	}

	public String getNomEq() {
		return nomEq;
	}

	public void setNomEq(String nomEq) {
		this.nomEq = nomEq;
	}

	public String getNomVj() {
		return nomVj;
	}

	public void setNomVj(String nomVj) {
		this.nomVj = nomVj;
	}

	public ArrayList<Jugador> getJugadores() {
		return jugadores;
	}

	public void setJugadores(ArrayList<Jugador> jugadores) {
		this.jugadores = jugadores;
	}
	
	@Override
	public String toString() {
		return "Equipo \nnomEq=" + nomEq + "\nnomVj=" + nomVj + "\njugadores:" + jugadores.toString() + "\n]\n";
	}

	public void agregarJugador(Jugador jugador) {
		jugadores.add(jugador);
	}
	
}
