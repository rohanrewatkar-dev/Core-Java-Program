package practice_java;

public class StringMutable {
public static void main(String[] args) {
	StringBuilder sb=new StringBuilder("Java");
	sb.append("Programming");
	System.out.println(sb);
	
	sb.append("Programming");
	sb.insert(0, "Learn");
	sb.replace(6, 10, "core");
	sb.delete(0, 6);
	sb.reverse();
	System.out.println(sb);
			
}
}
