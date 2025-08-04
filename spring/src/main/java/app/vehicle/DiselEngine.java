package app.vehicle;

import org.springframework.stereotype.Component;

@Component
public class DiselEngine implements Engine{
	
	public void run() {
		System.out.println("Hi Disel type");
	}

}
