package base;

import java.util.logging.*;

public class MainLoggerBasic {

	public static void main(String[] args) {
		Logger logger=Logger.getLogger(MainLoggerBasic.class.getName());
		
		logger.setUseParentHandlers(false);
		
		Handler handler=new ConsoleHandler();
		logger.addHandler(handler);
		handler.setLevel(Level.INFO);

		logger.info("Iniciando el programa");
		//logger.log(level.INFO, "Alternativa");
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