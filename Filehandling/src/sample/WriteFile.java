package sample;
import java.io.IOException;
import java.io.FileWriter;
public class WriteFile {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      
		try  {
			
			FileWriter myobj = new FileWriter("C:\\Users\\Lenovoi\\Desktop\\Sample\\Simple.text");
		
		myobj.write("this is my java file");
		myobj.close();
		
		}catch(IOException e) {
			System.out.println("an error occured");
		}
		
		
	}

}
