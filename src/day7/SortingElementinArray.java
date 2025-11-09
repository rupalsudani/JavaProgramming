package day7;

import java.util.Arrays;

public class SortingElementinArray {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		int a[]= {100,600,200,500,400};
		System.out.println("Before sorting..");
		System.out.println(Arrays.toString(a));
		
		System.out.println("After sorting..");
		Arrays.sort(a); //sort elements in array
		System.out.println(Arrays.toString(a));
	}

}
