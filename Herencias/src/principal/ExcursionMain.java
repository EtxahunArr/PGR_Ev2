package principal;

public class ExcursionMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		ExcursionCultural excursionC=new ExcursionCultural("1", Destino.CIUDAD, 25, 150, 10, true);
		
		System.out.println(excursionC.calcularPrecio());
		
		ExcursionBuceo excursionB=new ExcursionBuceo("1", Destino.CIUDAD, 25, 150, 10, false, 6, false);
		
		System.out.println(excursionB.toString());
		
	}
}