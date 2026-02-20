package com.hospital;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.SequenceInputStream;
import java.util.*;
public class hospital {

	public static void main(String[] args)throws IOException {
		FileInputStream fis1=new FileInputStream("C:\\Users\\2481313\\eclipse-workspace\\training\\src\\com\\hospital\\patient.properties");
		FileInputStream fis2=new FileInputStream("C:\\Users\\2481313\\eclipse-workspace\\training\\src\\com\\hospital\\doctores.properties");
		FileInputStream fis3=new FileInputStream("C:\\Users\\2481313\\eclipse-workspace\\training\\src\\com\\hospital\\appoinment.properties");
		SequenceInputStream sq1=new SequenceInputStream(fis1,fis2);
		SequenceInputStream sq2=new SequenceInputStream(sq1,fis3);
		int ch;
		while((ch=sq2.read())!=-1) {
			System.out.print((char)ch);
		}
		sq2.close();
	}

}
