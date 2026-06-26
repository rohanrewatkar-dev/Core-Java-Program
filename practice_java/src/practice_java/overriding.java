package practice_java;
class Employee1{
	public void work() {
		System.out.println("Employee is working hard for money");
		
	}
	
}
class Developer extends Employee1{
	public void work() {
		System.out.println("Developer develop wesites");
	}
	
}
public class overriding {
	public static void main(String[] args) {
		Employee1 w=new Employee1();
		w.work();
				
	}

}
