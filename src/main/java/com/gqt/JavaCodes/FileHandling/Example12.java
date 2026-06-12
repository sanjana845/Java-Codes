package com.gqt.JavaCodes.FileHandling;

import java.util.ArrayList;

public class Example12 {

	public static void main(String[] args) {
		ArrayList<Integer> al=new ArrayList<Integer>();
		al.add(100);
		al.add(50);
		al.add(150);
		al.add(25);
		al.add(75);
		al.add(125);
		al.add(175);
		System.out.println(al);
		System.out.println("------------");
		Integer min=al.stream().min((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("The min valued string is = "+min);
		Integer max=al.stream().max((s1,s2)->s1.compareTo(s2)).get();
		System.out.println("The max valued string is = "+max);

	}

}
