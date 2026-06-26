package practice_java;

public class StringMethodsDemo {
public static void main(String[] args) {
	String text ="Hello java World ";
	System.out.println("Original String"+text);
	System.out.println("Lenght"+text.length());
	System.out.println("Uppercase"+text.toUpperCase());
	System.out.println("Lowercase"+text.toLowerCase());
	System.out.println("Character at index 4"+text.charAt(4));
	System.out.println("Contains 'java':"+text.contains("java"));
	System.out.println("starts with 'Hello':"+text.startsWith("Hello"));
	System.out.println("Ends with'World':"+text.endsWith("World"));
	System.out.println("Index of 'Java':"+text.indexOf("Java"));
	System.out.println("Last Index of 'o':"+text.lastIndexOf("o"));
	System.out.println("Substring(6,10):"+text.substring(6));
	System.out.println("Replace:"+text.replace("Java","Python"));
	System.out.println("Is Empty:"+text.isEmpty());
	String spaces=" Java ";
	System.out.println("Trim:"+spaces.trim()+"");
	String fruits="Apple,Mango,Banana";
	String[] arr=fruits.split(",");
	System.out.println("Split Result:");
	for(String fruit : arr) {
		System.out.println(fruit);
		
	}
	String joined=String.join("_","Java","Python","C++");
	System.out.println("join:"+joined);
	System.out.println("Repeat:"+"Hi".repeat(3));
	
	
	
			
}
}
