package principal;

public class Trabajador extends Persona {

	private String user;
	private String contra;
	private Cargo cargo;
	
	public Trabajador(String dni, String nom, String user, String contra, Cargo cargo) {
		super(dni, nom);
		this.user = user;
		this.contra = contra;
		this.cargo = cargo;
	}

	public String getUser() {
		return user;
	}

	public void setUser(String user) {
		this.user = user;
	}

	public String getContra() {
		return contra;
	}

	public void setContra(String contra) {
		this.contra = contra;
	}

	public Cargo getCargo() {
		return cargo;
	}

	public void setCargo(Cargo cargo) {
		this.cargo = cargo;
	}

	@Override
	public String toString() {
		return "Trabajador [user=" + user + ", contra=" + contra + ", cargo=" + cargo + "]";
	}

	@Override
	public void visualizar() {
		// TODO Auto-generated method stub
		
	}
	
}
