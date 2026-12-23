package aiml;
import java.io.*;
public class Demo1 {
		static void readFile() throws IOException{
			FileReader file=new FileReader("student.txt");
			file.close();
			
		}
		public static void main(String[] args) {
			try {
				readFile();
			}
			catch(IOException e) {
				System.out.println("file error");

			}
	}

}
