package principal;

import java.util.*;

public class PrincipalTorneo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Scanner sc=new Scanner(System.in);
		ArrayList<Equipo> equipos=new ArrayList<Equipo>();

		equipos.add(new Equipo("A", "Tetris", new ArrayList<Jugador>()));
		equipos.add(new Equipo("B", "Tetris", new ArrayList<Jugador>()));
		equipos.add(new Equipo("C", "Tetris", new ArrayList<Jugador>()));


		
		equipos.get(0).agregarJugador(new Jugador("1", 18, 3));
		equipos.get(0).agregarJugador(new Jugador("2", 18, 3));
		equipos.get(0).agregarJugador(new Jugador("3", 18, 3));
		
		equipos.get(1).agregarJugador(new Jugador("4", 18, 3));
		equipos.get(1).agregarJugador(new Jugador("5", 18, 3));
		equipos.get(1).agregarJugador(new Jugador("6", 18, 3));
		
		equipos.get(2).agregarJugador(new Jugador("7", 18, 3));
		equipos.get(2).agregarJugador(new Jugador("8", 18, 3));
		equipos.get(2).agregarJugador(new Jugador("9", 18, 3));

		for(int i=0; i<equipos.size(); i++) {	
			System.out.println(equipos.get(i).toString());
		}

		System.out.println("mete nom");
		String nomEq=sc.nextLine();
		
		for(int i=0; i<equipos.size(); i++) {	
			if(nomEq.equalsIgnoreCase(equipos.get(i).getNomEq())) {
				System.out.println("mete nom");
				String nomJg=sc.nextLine();
					
				for(int j=0; j<equipos.get(i).getJugadores().size(); j++) {
					if(nomJg.equalsIgnoreCase(equipos.get(i).getJugadores().get(j).getNombre())) {
						System.out.println("sumar");
						int suma=Integer.parseInt(sc.nextLine());
						equipos.get(i).getJugadores().get(j).sumarPuntos(suma);
					}
				}
			}
		}
		
		equipos.get(1).getJugadores().get(1).sumarPuntos(9);
		
		for(int i=0; i<equipos.size(); i++) {	
			System.out.println(equipos.get(i).toString());
		}
	}
}