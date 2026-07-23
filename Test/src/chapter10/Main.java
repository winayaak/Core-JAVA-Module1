package chapter10;

public class Main {
public static void main(String[] args) {
	String a="hello world";
	System.out.println(a.length());
	System.out.println(a.compareTo("hello"));
	String b="hwll";
	String c="wrld";
	System.out.println(b.concat(c));
	System.out.println(b.trim());
	System.out.println(b.replace('w', 'e'));
	Integer integer=new Integer(23);
	System.out.println(integer);
}
}
