package java_Exceptionhandling;

import java.io.FileWriter;
import java.io.IOException;

public class ExceptionExample5 {

	public static void main(String[] args) {
		
		try {
			FileWriter fw = new FileWriter("Happy.txt");
			fw.write("welcome to java developer");
			fw.close();
		} catch (IOException e) {
			
			e.printStackTrace();
		}

	}

}

