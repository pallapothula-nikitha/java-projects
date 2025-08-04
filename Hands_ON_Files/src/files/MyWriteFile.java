package files;
import java.io.*;
public class MyWriteFile {

	public static void main(String[] args) throws IOException, FileNotFoundException{
		// TODO Auto-generated method stub
		//BufferedWriter writer=null;
		FileReader fr = null;
		try(BufferedWriter writer = new BufferedWriter(new FileWriter("data2.txt"))) { //new try catch constructor 
			//FileWriter fw= new FileWriter("data2.txt");
			//writer = new BufferedWriter(new FileWriter("data2.txt"));
			writer.write("HI bro how are you");
			writer.newLine();
			writer.write("LIne 2");
			writer.close();
			fr=new FileReader("data2.txt");
			BufferedReader br =new BufferedReader(fr);
			String l = br.readLine();
			while(l!=null) {
				System.out.println(l);
				l=br.readLine();
			}
			br.close();
		}catch(IOException e) {
			System.out.println(e.getLocalizedMessage());
			System.out.println("Error opening the file");
		}
		finally {
			//writer.close();
			System.out.println("Its final");
			
		}
		System.out.println("Program ends here");

	}

}
