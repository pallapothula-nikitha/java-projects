package handle;
import java.io.*;
import java.util.*;
//public class Filehandling {
//	public static void main(String[] args) {
//		// TODO Auto-generated method stub
//		FileReader fr = null;
//		try {
//			 fr = new FileReader("data.txt");
//			 //File fwrite = new File("Write.txt"); 
//			 FileWriter myWriter = new FileWriter("Write.txt");
//		     myWriter.write("Files in Java might be tricky, but it is fun enough!");
//		     myWriter.close();
//			 Scanner myReader = new Scanner(fr);
//		      while (myReader.hasNextLine()) {
//		        String data = myReader.nextLine();
//		        System.out.println(data);
//		      }
//		     // myReader.close();
//		      fr = new FileReader("Write.txt");
//		      Scanner myReade = new Scanner(fr);
//		      while (myReade.hasNextLine()) {
//		        String data = myReade.nextLine(
//		        		);
//		        System.out.println(data);
//		      }
//		      myReade.close();
//		      //Here the Scanner coming to the last line while it read everything from the file then it goes to the last line from then the BufferReader is reading the file from next line and the file doent consist anything so it doesnt have anything there  
//		     // FileReader fr1=new FileReader("Write.txt");
//		      BufferedReader br = new BufferedReader(fr);//fr1
//		      String l=br.readLine();
//		      while(l!=null) {
//		    	  System.out.println(l);
//		      	  l=br.readLine();
//		      }
//		      br.close();
//		      myReader.close();
//			
//		}catch(FileNotFoundException e) {
//			System.out.println(e.getMessage());
//			System.out.println("Hey! enter the file name");
//		}catch(IOException e) {
//			System.out.println("Error while Reading");
//		}
//		finally {
//			try {
//				if(fr!=null)
//				fr.close();
//			}catch(IOException e) {
//				System.out.println("Error while closing the file");
//			}
//		}
//		System.out.println("The program ends");
//	}
//}


public class Filehandling {
//	public static void main(String[] args) {
    String fileName;
	FileReader fr=null;
	BufferedReader br = null;
	
	public void open(String f) throws FileNotFoundException{
		fileName = f;
		fr= new FileReader(fileName);
		 br = new BufferedReader(fr);
//		String l=br.readLine();
//		while(l!=null)
//		{
//			System.out.println(l);
//			l=br.readLine();
//		}
		
	}
	public void read() {
		String line=readLine();
		while(line !=null) {
			System.out.println(line);
			line = readLine();
		}
		
	}
	public String readLine() {
		String line = null;
		try {
			line = br.readLine();
		}catch(IOException e) {
				System.out.println("Error Reading a file");
		}
		return line;
		
	}
	public void close() throws IOException {
		fr.close();
		br.close();
	}
}