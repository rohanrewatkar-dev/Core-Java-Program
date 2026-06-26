package practice_java;
class  AreaCalculator{
	public void area (int side) {
		System.out.println(side * side);
	}
	public void Area(int lenghth , int breadth) {
		System.out.println(lenghth*breadth);
	}
	
}
public class polymorphism1 {
public static void main(String[] args) {
	AreaCalculator c=new AreaCalculator();
	c.area(20);
	c.Area(10, 200);
	
	
}
}
