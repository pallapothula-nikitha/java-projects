package hidden;

import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodHandles.Lookup;
import java.lang.reflect.Method;
import java.nio.file.Files;
import java.nio.file.Paths;

public class Main {

	public static void main(String[] args) throws Throwable {
		// 1. Load class bytes
		byte[] classBytes = Files.readAllBytes(Paths.get( "HelloHidden.class" ));
		 Lookup lookup = MethodHandles.lookup(); 
		 // 2. Get a Lookup instance
		 // 3. Define hidden class 
		 Class<?> hiddenClass = lookup.defineHiddenClass( classBytes , true).lookupClass(); 
		 // 4. Use reflection to create instance and call method
		 Object instance = hiddenClass.getDeclaredConstructor().newInstance(); 
		 Method method = hiddenClass.getMethod("sayHello");
		 method.invoke(instance); // Output: Hello from hidden class! }
	}

}
