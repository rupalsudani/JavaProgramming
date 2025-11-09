package day20;
import java.util.*;
public class HashSetData {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		//declaration
		HashSet myset = new HashSet();
		//Set myset = new HashSet();
		//HashSet<String> myset = new HashSet<String>();//only String Data in collection
		
		//adding element to HashSet
		myset.add(100);
		myset.add(10.5);
		myset.add("welcome");
		myset.add('A');
		myset.add(100);
		myset.add( null);
		myset.add(null);
		
		//printing hasset
		System.out.println(myset);//[null, A, 100, 10.5, welcome]
		
		//size of HashSet
		System.out.println(myset.size());//5
		//removing element from hasset
		myset.remove(10.5);//value
		System.out.println("after removing:" +myset);//[null, A, 100, welcome]
		
		//inserting element - not possible
		//accessing specific element - not possible
		
		//convert HasSet to ArrayList
		ArrayList al = new ArrayList(myset);
		System.out.println(al);//[null, A, 100, welcome]
		System.out.println(al.get(2));//100
		
		//read all elements using loop
		/*for(Object x: myset)
		{
			System.out.println(x);
		}*/
		//using iterator
		Iterator it = myset.iterator();
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
		//clear all elements in HashSet
		myset.clear();
		System.out.println("Set is empty?" +myset.isEmpty());
		
		
		
		
		

	}	

}
