package aiml;

import java.io.*

public class aiml {
	public static void main(String[] args) {
		try {
			FileReader file=new FileReader("student.txt");
			System.out.println("file open by chandan");
			file.close();
		}
		catch(IOException e) {
			System.out.println(e.getMessage());
		}
			
		}


}
