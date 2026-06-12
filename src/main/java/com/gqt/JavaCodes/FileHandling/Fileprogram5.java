package com.gqt.JavaCodes.FileHandling;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Fileprogram5 {

	public static void main(String[] args) throws IOException {
		String p1="D:\\IOPrograms\\DBOSS.jpg";
		String p2="D:\\IOPrograms\\DBOSS1.jpg";
		
		FileInputStream fis=new FileInputStream(p1);
		BufferedInputStream bis=new BufferedInputStream(fis);
		int temp;
		FileOutputStream fos=new FileOutputStream(p2);
		BufferedOutputStream bos=new BufferedOutputStream(fos);
		while((temp=bis.read())!=-1) {
			bos.write(temp);
		}
		bos.close();
		bis.close();
		fos.close();
		fis.close();

	}

}
