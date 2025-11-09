package day9;

import java.util.Arrays;

public class MutableVsImmutable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//mutable - can change it
		int a[]= {20,10,40,30,60};
		System.out.println("before sorting" +Arrays.toString(a));
		Arrays.sort(a); //mutable
		System.out.println("after sorting" +Arrays.toString(a));
		
		//immutable - can not change
		String s = new String("welcome");
		System.out.println(s); 	//welcome
		s.concat("java");
		System.out.println(s);	//welcome //immutable we can not change
		
		
	}

}
