package com.employee;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.*;
public class serAndDe
{
public static void main(String args[]) throws IOException,ClassNotFoundException
{
	//serilization
FileOutputStream fos=new FileOutputStream("C:\\Users\\2481313\\eclipse-workspace\\training\\src\\com\\employee\\emp.ser");
ObjectOutputStream obs=new ObjectOutputStream(fos);
obs.writeObject(new emp(101,"Subham",233));

FileInputStream fis=new FileInputStream("C:\\Users\\2481313\\eclipse-workspace\\training\\src\\com\\employee\\emp.ser");
ObjectInputStream ois=new ObjectInputStream(fis);
emp e=(emp)ois.readObject();
System.out.println(e.id+"   "+e.name +"  "+e.salary);
obs.close();
ois.close();
}


}
