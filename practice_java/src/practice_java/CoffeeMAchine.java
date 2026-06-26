package practice_java;
class Boil extends Thread{
	public void run() {
		System.out.println("Water Boiling💦");
		
}
class HeatMilk extends Thread{
	public void run() {
		System.out.println("Milk🍼️");
	}
}
class  Grind extends Thread{
	public void run() {
		System.out.println("Grinding Coffee☕️");
		
	}
}
public class CoffeeMAchine {
	public static void main(String[] args) {
		Boil t1=new Boil();
		HeatMilk h1=new HeatMilk();
		Grind g1=new Grind();
		
		t1.start();
		h1.start();
		g1.start();
		
	}

}
