package principal;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 
	        Vehiculo v1 = new Vehiculo("Genérico", "2025"); 
	        Vehiculo v2 = new Auto("Toyota", "Corolla", 4); 
	        Vehiculo v3 = new Moto("Honda", "CBR", 600); 
	        procesarVehiculo(v1);
	        procesarVehiculo(v2);
	        procesarVehiculo(v3);

	}
	public static void procesarVehiculo(Vehiculo v)
	{
	    v.mostrarInfo(); 
	    
	    if (v instanceof Auto) { 
	        Auto a = (Auto) v; // CAST 
	        a.tocarBocina(); 
	        ((Auto) v).tocarBocina();
	        
	
	    } else if (v instanceof Moto) { 
	        Moto m = (Moto) v; // CAST 
	        m.hacerWheelie(); 
	
	      
	    } else { 
	        System.out.println("Vehículo genérico sin acciones especiales."); 
	    } 
	    System.out.println("--------------------------------------");
	}
}