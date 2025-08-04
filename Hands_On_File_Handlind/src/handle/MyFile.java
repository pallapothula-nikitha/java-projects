//package handle;
//
//import java.io.FileNotFoundException;
//import java.io.IOException;
//
//public class MyFile {
//
//	public static void main(String[] args) throws IOException {
//		// TODO Auto-generated method stub
//		String filename = "data.txt";
//		Filehandling myFile = new Filehandling();
//		try {
//			myFile.open(filename);
//			myFile.read();
//		}catch(FileNotFoundException e) {
//			System.out.println(e.getMessage());
//			e.printStackTrace();
//		}
//		finally {
//			System.out.println();
//			myFile.close();
//		}
//		System.out.println("Program ends");
//	}
//
//}
