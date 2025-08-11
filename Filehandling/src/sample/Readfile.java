package sample;
import java.io.File;

import java.io.FileNotFoundException;
import java.util.Scanner;

public class Readfile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
	try {
		
		File myobj = new File("C:\\Users\\Lenovoi\\Desktop\\Sample\\Simple.text");
		
		Scanner myreader = new Scanner(myobj);
		while(myreader.hasNextLine()) {
			String data = myreader.nextLine();
			System.out.println(data);
			
		}
	}catch(FileNotFoundException e) {
		e.printStackTrace();
	}

	}

}
