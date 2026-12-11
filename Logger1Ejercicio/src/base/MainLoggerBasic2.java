package base;

import java.io.IOException;
import java.util.logging.*;

public class MainLoggerBasic2 {

	public static void main(String[] args) {
		Logger logger=Logger.getLogger(MainLoggerBasic2.class.getName());
		logger.setUseParentHandlers(false);
		
		FileHandler filehandler=null;

		try {
			filehandler=new FileHandler("logs/calculadora.log",true);	
			filehandler.setLevel(Level.ALL);
			filehandler.setFormatter(new SimpleFormatter());
			logger.addHandler(filehandler);
		} catch (IOException e) {
			System.err.println("No se ha podido crear el fichero: "+e.getMessage());
			return;
		}
		
		logger.setLevel(Level.ALL);

		Calculator calc = new Calculator();

		logger.info("Suma de 3+4");
		double r1 = calc.add(3, 4);
		logger.info("Resultado: "+r1);

		logger.info("Resta de 7-4");
		double r4 = calc.sub(7, 4);
		logger.info("Resultado: "+r4);
		
		logger.info("Multiplicacion de 5*2");
		double r2 = calc.mul(5, 2);
		logger.info("Resultado: "+r2);
		
		try {
			calc.div(10, 0);			
		}catch(ArithmeticException e) {
			logger.severe("Error"+e.getMessage());
		}
		logger.info("Programa finalizado");
	}
}