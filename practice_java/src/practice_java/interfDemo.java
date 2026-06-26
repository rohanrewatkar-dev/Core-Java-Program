package practice_java;
interface ATM1{
	void withdraw();
	
}
class axis implements ATM1{
	 public void withdraw() {
		System.out.println("Money withdraw sucessfully");
}
	 public void show() {
		 System.out.println("Hello");
	 }
}
public class interfDemo {
public static void main(String[] args) {
	axis a=new axis();
	a.withdraw();
}
}
