package app.vehicle;

import org.springframework.stereotype.Component;

@Component
public class Car {
	private Engine e;
	public Car(Engine eng) {
		this.e = eng;
	}
	public void start() {
		e.run();
	}
	
}
