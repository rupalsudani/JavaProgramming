package day20;
import java.util.*;
public class ArrayListDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//Desclaration
		//ArrayList mylist = new ArrayList();
		//List mylist= new ArrayList();
		
		//ArrayList<Integer> mylist = new ArrayList<Integer>();
		//ArrayList<String> mylist = new ArrayList<String>();
		//ArrayList<Employee> mylist = new ArrayList<Employee>();//user defined objects
		
		ArrayList mylist = new ArrayList();
		//Adding data into ArrayList
		mylist.add(100);
		mylist.add(10.5);
		mylist.add('A');
		mylist.add("welcome");
		mylist.add(true);
		mylist.add(null);
		mylist.add(100);
		mylist.add(null);
		
		//size of ArrayList
		System.out.println("size of an ArrayList : " +mylist.size());
		
		//printing ArrayList
		System.out.println("printing data from ArrayList: " +mylist);
		
		//remove element from Arraylist
		mylist.remove(6);
		
		//after removing check size and print arraylist
		System.out.println("after removing size of an ArrayList : " +mylist.size());
		
		System.out.println("after removing from ArrayList: " +mylist);
		
		mylist.add(3, 100);
		System.out.println("after insert value in ArrayList: " +mylist);
		
		//modify element 100 to 300
		mylist.set(3, 300);
		System.out.println("after replacing value in ArrayList: " +mylist);
		
		//access/get specific element
		System.out.println(mylist.get(4));
		
		//reading all element from arraylist
		
		//approach1 using normal for loop
		/*for(int i=0;i<mylist.size();i++)
		{
			System.out.println(mylist.get(i));
		}
		*/
		//Approach 1 using enhances for loop 
	/*	for(Object x: mylist) {
			System.out.println(x);
		}*/
		
		//Approach3 using Iterator
		Iterator<Object>it = mylist.iterator();//<Object> is optional which specily what type of data collection is holding
		while(it.hasNext())
		{
			System.out.println(it.next());
		}
		
	
		//checking Arraylist is empty or not
		System.out.println(mylist.isEmpty()); //false
		
		//remove all data from arraylist
		 ArrayList mylist2 = new ArrayList();
		 mylist2.add(100);
		 mylist2.add(10.5);
		 mylist2.add('A');
		 
		 mylist.removeAll(mylist2);
		 System.out.println("After removing multiple element: "+ mylist);
		 
		 //remove all elements /clear
		 mylist.clear();
		 System.out.println("Is arraylist empty?: " + mylist.isEmpty());//true
		
	}
}
