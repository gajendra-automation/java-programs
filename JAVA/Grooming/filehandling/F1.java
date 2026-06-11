package filehandling;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class F1 {
	public static void main(String[]args) throws IOException {
		String path="C:\\Users\\Gajendra\\Documents\\F1.txt";
		try {
			FileOutputStream fos = new FileOutputStream(path);
			fos.write('A');
			fos.close();
		}catch(FileNotFoundException e) {
			System.out.println("File not created");
		}
		System.out.println("Data has written into file");
	}
}
