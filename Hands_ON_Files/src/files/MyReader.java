package files;
import java.io.*;
public class MyReader {
	String filename1;
	String filename2;
	FileReader fr1 = null;
	BufferedReader br1 =null;
	FileReader fr2 = null;
	BufferedReader br2 =null;
	public void open(String f1,String f2) throws FileNotFoundException {
		filename1 = f1;
		fr1=new FileReader(filename1);
		br1 = new BufferedReader(fr1);
		filename2 = f2;
		fr2=new FileReader(filename2);
		br2 = new BufferedReader(fr2);
	}
	public void read() throws IOException {
		String l1 = readLine1();
		String l2 = readLine2();
		while(l1!=null && l2!=null) {
			System.out.println(l1);
			System.out.println(l2);
			l1=readLine1();
			l2=readLine2();
		}
		while(l1!=null) {
			System.out.println(l1);
			l1=readLine1();
		}
		while(l2!=null) {
			System.out.println(l2);
			l2=readLine2();
		}
	}
	public String readLine1() throws IOException {
		String l=null;
		try {
			l = br1.readLine();
		}catch(IOException e) {
				System.out.println("Error Reading a file");
		}
		return l;
	}
	public String readLine2() throws IOException {
		String l=null;
		try {
			l = br2.readLine();
		}catch(IOException e) {
				System.out.println("Error Reading a file");
		}
		return l;
	}
	public void close() throws IOException {
		br1.close();
		fr1.close();
		fr2.close();
		br2.close();
	}
}
