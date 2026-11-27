package principal;

public class Auto extends Vehiculo{
	 private int cantidadPuertas; 
	 
	    public Auto(String marca, String modelo, int cantidadPuertas) { 
	        super(marca, modelo); 
	        this.cantidadPuertas = cantidadPuertas; 

}
	    @Override 
	    public void mostrarInfo() { 
	        // Llamada al método del padre 
	        super.mostrarInfo(); 
	        System.out.println("Auto con " + cantidadPuertas + " puertas"); 
	    } 
	 
	    public void tocarBocina() { 
	        System.out.println("El auto toca la bocina: ¡Beep Beep!"); 
	    } 
}