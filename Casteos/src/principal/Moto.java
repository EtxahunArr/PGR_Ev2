package principal;

 public class Moto extends Vehiculo { 
 
    private int cilindrada; 
 
    public Moto(String marca, String modelo, int cilindrada) { 
        super(marca, modelo); 
        this.cilindrada = cilindrada; 
    } 
 
    @Override 
    public void mostrarInfo() { 
        // Llamada al método del padre 
        super.mostrarInfo(); 
        System.out.println("Moto de " + cilindrada + "cc"); 
    } 
 
    public void hacerWheelie() { 
        System.out.println("La moto hace un wheelie: ¡Wooo!"); 
    } 
} 