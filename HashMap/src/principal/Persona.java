package principal;

public abstract class Persona {

	private String dni;
	private String nom;
	
	public Persona(String dni, String nom) {
		super();
		this.dni = dni;
		this.nom = nom;
	}
	
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	
	public void visualizar() {
		System.out.println("dni: " + dni);
		System.out.println("nom: " + nom);
	}
	
}
