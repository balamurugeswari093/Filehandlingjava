package sample;

import java.io.File;

public class Createfile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		try {
			
			File obj = new File("C:\\Users\\Lenovoi\\Desktop\\Sample\\Simple.text");
			
			if(obj.createNewFile()) {
			System.out.println("file was created");	
			
		} else {
			
			System.out.println("error occured");
			
		}
		
		
	}catch(Exception e) {
		System.out.println("an error occured");
	}

}

}