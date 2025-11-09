package day20;
import java.util.*;
import java.util.Map.Entry;
public class HashMapDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//declaration
	//	HashMap hm = new HashMap();
		//Map hm = new HashMap();
		HashMap<Integer,String> hm = new HashMap<Integer,String>();
		
		//adding pairs
		hm.put(101, "John");
		hm.put(102,"Scott");
		hm.put(103,"Mary");
		hm.put(104,"Scott");
		hm.put(101,"David"); 
		
		System.out.println(hm);//old key replaced with new value
		
		System.out.println("size of hashmp "+ hm.size());
		
		//remove pair
		hm.remove(103); //103 is key of pair
		System.out.println("after removing pair:" +hm);
		
		//retrieve value of key
		System.out.println(hm.get(101));
		
		//get all key from hashMAP
		System.out.println(hm.keySet());//[101, 102, 104]
		System.out.println(hm.values());//only values[David, Scott, Scott]
		
		//retrieve key-value
		System.out.println(hm.entrySet());//[101=David, 102=Scott, 104=Scott]
		
		//  reading data from hashmap
		for(int k:hm.keySet())
		{
			System.out.println(k + " " +hm.get(k));
		}
		
		Iterator<Entry<Integer, String>> it = hm.entrySet().iterator();
		while(it.hasNext())
		{
			//System.out.println(it.next());
			Entry<Integer, String> entry = it.next();
			System.out.println(entry.getKey()+ "  "+ entry.getValue());
		}
		
		//clear everything from hashmap
		hm.clear();
		System.out.println(hm.isEmpty());//true
	}

}
