package files;

import java.io.FileNotFoundException;
import java.io.IOException;

public class MyFile {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub
		String filename1 = "data.txt";
		String filename2 = "data1.txt";
		MyReader r1 = new MyReader();
		try {
			//r1.open(filename2);
			r1.open(filename1, filename2);
			r1.read();
		}catch(FileNotFoundException e) {
			System.out.println(e.getMessage());
			System.out.println("Error opening file");
		}
		finally {
			r1.close();
		}
		System.out.println("System stops here");

	}

}
