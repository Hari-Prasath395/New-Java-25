package day19;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

public class CheckedExceptions {

	public static void main(String[] args) throws FileNotFoundException {

		System.out.println("Program is started");
		System.out.println("Program is in progress");

		FileInputStream file = new FileInputStream("C:\\Users\\hari\\Downloads\\fileInputStream.txt");
		try {
			System.out.println(file.read());
		} catch (IOException e) {

			e.printStackTrace();
		}
		System.out.println("Program is Ended");

	}

}
