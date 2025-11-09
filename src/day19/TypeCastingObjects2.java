package day19;
//Cat ct = (Cat)an;


class Animal{}
class Dog extends Animal{}
class Cat extends Animal{}

public class TypeCastingObjects2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		//rule 1 : conversion is valid or not
		//type of 'D' and 'C' must have some relationship(either parent to child or child to parent)
		
		
		//Animal an = new Dog(); //valid as per rule 1
		//Cat ct = (Cat)an;
		
		//Dog dg = new Dog();
		//Cat ct= (Cat) dg; //invalid as per rule 1
		
		//Rule 2 :  assginment is valid or not
		//'C' must be either same or child of 'A'
		
		//Animal an = new Dog();
		//Cat ct=(Cat) an; //valid as per rule 2
		
		//Animal an = new Dog();
		//Cat ct=(Dog) an; // invalid as per rule 2
		
		//Rule 3 -: 
		//The underlying object type of 'D' must me same or Parent of 'C'
		//Animal an = new Dog();
		//Cat ct=(Cat) an; //Invalid as per rule 3
		
		//Rule1 rule 2 rule 3
		Animal an=new Dog();
		Dog dg=(Dog) an; //valid as per all rule
		
		
		
		
		
	}

}
