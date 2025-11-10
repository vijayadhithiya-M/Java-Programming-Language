package java_Exceptionhandling;

import java.net.InetAddress;
import java.net.UnknownHostException;

public class CheckedException {

	public static void main(String[] args) {
		
		try {
			InetAddress check = InetAddress.getLocalHost();
			System.out.println(check);
		} catch (UnknownHostException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

}

