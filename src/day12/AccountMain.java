package day12;

public class AccountMain {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Account acc=new Account();
		acc.setAccno(1001);
		System.out.println(acc.getAccno());
		acc.setAccname("john");
		System.out.println(acc.getAccname());
		acc.setAmount(100.23);
		System.out.println(acc.getAmount());
	}

}
