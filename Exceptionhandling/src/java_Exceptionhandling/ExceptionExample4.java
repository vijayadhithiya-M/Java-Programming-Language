package java_Exceptionhandling;

import java.io.File;
import java.io.IOException;

public class ExceptionExample4 {

	public static void main(String[] args) {
		
		File f = new File("Happy.txt");
		try {
			if(f.createNewFile())
			{
				System.out.println("file created success");
			}
			else
			{
				System.out.println("file not created");
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

