package org.tnsif.cg.c2tc.exceptionhandling;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class IOExceptionDemo {

	public static void main(String[] args) throws IOException {
		
		//BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Dell\\Desktop\\summary.txt"));
		//BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Dell\\Desktop\\demo.txt"));
		try {
			BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Dell\\Desktop\\demo1.txt"));

			String data = " ";
			while((data = br.readLine()) != null) {
				System.out.println(data);
			}
		} catch(Exception e) {
			System.out.println(e);
		}
		
		//br.close();
	}
}


