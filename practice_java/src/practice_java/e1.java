package practice_java;
class Employee{
	private int id;
	private String name;
	private int salary;
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public int getSalary() {
		return salary;
	}
	public void setSalary(int salary) {
		this.salary = salary;
	}
}

public class e1 {
public static void main(String[] args) {
	Employee e=new Employee();
	e.setId(123987);
	e.setName("Rohan");
	e.setSalary(150000);
	System.out.println("ID name:"+ e.getId());
	System.out.println("Emplyee:"+ e.getName());
	System.out.println("Salary:"+ e.getSalary());
	
	
}
}
