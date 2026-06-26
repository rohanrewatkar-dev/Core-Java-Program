package practice_java;
class Calculator{
	public void add(int a,int b) {
		System.out.println(a+b);
	}
	public void add(int a,int b,int c){
		System.out.println(a+b+c);
	}
}
public class polymorphismDemo {
   public static void main(String[] args) {
	Calculator C=new Calculator();
	C.add(10, 12);
	C.add(10, 20, 29);
	
}
}
