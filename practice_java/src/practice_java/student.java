package practice_java;



class person{
	person(String name,String course){
		System.out.println("Name :"+name + " Course :"+ course);
		
		
	}
}
public class student extends person {

	student(String name,String course){
		super(name,course);
		
	}
	public static void main(String[] args) {
		student S=new student("Rohan","java");
	}
	
}