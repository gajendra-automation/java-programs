package filehandling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class F2 {
	public static void main(String[]args) throws IOException {
		String path="C:\\Users\\Gajendra\\Documents\\F1.txt";
		try {
			FileOutputStream fos=new FileOutputStream(path);
		    String s="BlueBirch";
		    byte[]b=s.getBytes();
		    fos.write(b);
		    fos.close();    
		}catch(FileNotFoundException e) {
			System.out.println("file created");
		}
		System.out.println("Data has written into the file");
	}
}
