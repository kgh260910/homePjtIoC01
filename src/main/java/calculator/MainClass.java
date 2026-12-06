package calculator;

import org.springframework.context.support.GenericXmlApplicationContext;

public class MainClass {

	public static void main(String[] args) {
		
		GenericXmlApplicationContext ctx =
				new GenericXmlApplicationContext("classpath:applicationContext.xml");

		CalAssembler assembler = 
				ctx.getBean("calAssembler", CalAssembler.class);
				assembler.calculate();
		
		ctx.close();
	}

}
