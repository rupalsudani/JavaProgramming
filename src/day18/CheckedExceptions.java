package day18;

public class CheckedExceptions {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		System.out.println("program started..");
		System.out.println("program in progress");
		try {
		Thread.sleep(5000);
		}
		catch(InterruptedException e)
		{
			System.out.println();
		}
		System.out.println("program execute");
		System.out.println("program exited");
	}

}
