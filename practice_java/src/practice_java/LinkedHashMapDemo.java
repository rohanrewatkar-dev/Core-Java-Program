package practice_java;

public class LinkedHashMapDemo {
	public static void main(String[] args) {
		java.util.LinkedHashMap<Integer, String>Students=new java.util.LinkedHashMap<Integer, String>();
		Students.put(101, "Rohan");
		Students.put(107, "Rahul");
		Students.put(104, "Sohan");
		Students.put(102, "Rohan");
		System.out.println(Students);
	}

}
