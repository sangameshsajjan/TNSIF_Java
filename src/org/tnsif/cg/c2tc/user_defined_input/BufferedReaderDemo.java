package org.tnsif.cg.c2tc.user_defined_input;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
public class BufferedReaderDemo {

	public static void main(String[] args) throws IOException 
	{
		BufferedReader br=new BufferedReader(new FileReader ("C:\\Users\\C Dhanush\\Desktop\\demo.txt"));
		String data=" ";
		while((data=br.readLine())!=null)
		{
			System.out.println(data);
		}
		br.close();

	}

}