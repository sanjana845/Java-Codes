package com.gqt.JavaCodes.FileHandling;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

class Cricketer implements Serializable{
	String name;
	String country;
	int runs;
	int wickets;
	int catches;
	
	public Cricketer(String name,String country,int runs,int wickets,int catches) {
		super();
		this.name=name;
		this.country=country;
		this.runs=runs;
		this.wickets=wickets;
		this.catches=catches;
	}
	void display() {
		System.out.println(name);
		System.out.println(country);
		System.out.println(runs);
		System.out.println(wickets);
		System.out.println(catches);
	}
}
public class FileProgram7 {

	public static void main(String[] args) throws IOException, ClassNotFoundException {
		String p1="D:\\IOPrograms\\Cricketer.txt";
		FileInputStream fos=new FileInputStream(p1);
		ObjectInputStream ois=new ObjectInputStream(fos);
		Cricketer c1=(Cricketer) ois.readObject();
		c1.display();

	}

}
