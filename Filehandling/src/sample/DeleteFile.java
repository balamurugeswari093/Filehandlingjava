package sample;

import java.io.File;

public class DeleteFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		File myobj = new File("C:\\Users\\Lenovoi\\Desktop\\Sample\\simple.text");
		if(myobj.delete()) {
			System.out.println("file deleted");
		}else {
			System.out.println("error");
		}
		
	}

}
