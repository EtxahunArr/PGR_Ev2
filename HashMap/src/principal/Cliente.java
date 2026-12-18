package principal;

import java.time.LocalDate;
import java.util.*;

public class Cliente extends Persona {

	private LocalDate fecAlta;
	private HashMap<String,Entrenamiento> entCliH;
	private int contador;
	
	public Cliente(String dni, String nom, LocalDate fecAlta) {
		super(dni, nom);
		this.fecAlta = fecAlta;
		this.entCliH = new HashMap<String,Entrenamiento>();
		this.contador=0;
	}

	public LocalDate getFecAlta() {
		return fecAlta;
	}

	public void setFecAlta(LocalDate fecAlta) {
		this.fecAlta = fecAlta;
	}

	public HashMap<String, Entrenamiento> getEntCliH() {
		return entCliH;
	}

	public void setEntCliH(HashMap<String, Entrenamiento> entCliH) {
		this.entCliH = entCliH;
	}

	@Override
	public void visualizar() {
		
		TreeMap<String,Entrenamiento> entCliT=new TreeMap<>(entCliH);
		
		Iterator<Map.Entry<String,Entrenamiento>> itEntCliH=entCliT.descendingMap().entrySet().iterator();
		
		System.out.println("dni: " + super.getDni());
		System.out.println("nom: " + super.getNom());
		System.out.println("fecAlta: " + fecAlta);
		System.out.println("Entrenamiento/s:");
		
		while (itEntCliH.hasNext()) {
			Map.Entry<String,Entrenamiento> parejaV=itEntCliH.next();
			System.out.println(parejaV);
		}
		
	}
	
	public void agregarEntrenamiento(Entrenamiento ent) {
		entCliH.put("WOD-"+(100+contador), ent);
		contador++;
	}
	
	public void sumarDiaEnt() {
		
		Iterator<Map.Entry<String,Entrenamiento>> itEntCliH=entCliH.entrySet().iterator();
		
		while (itEntCliH.hasNext()) {
			Map.Entry<String,Entrenamiento> pareja=itEntCliH.next();
			Entrenamiento ent=pareja.getValue();
			
			ent.setFecha(ent.getFecha().plusDays(1));
		}
	}
}
