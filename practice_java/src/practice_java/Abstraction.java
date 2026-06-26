package practice_java;
abstract class ATM{
	abstract void withdraw();
}
class HDFC extends ATM{
	void withdraw() {
		System.out.println("Money withdraw successfully");
		
	}
}
public class Abstraction {
public static void main(String[] args) {
	ATM a=new HDFC();
	a.withdraw();
}

}
