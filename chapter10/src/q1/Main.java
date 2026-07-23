package q1;

public class Main {
	public static void main(String[] args) {
		String str = "hello world";
		System.out.println(str.length());
		System.out.println(str.compareTo("hello"));
		String s1 = "hwll";
		String s2 = "wrld";
		System.out.println(s1.concat(s2));
		System.out.println(s1.trim());
		System.out.println(s1.replace('w', 'e'));
		System.out.println(String.valueOf(23));
		Integer integer = new Integer(23);
		System.out.println(integer);
	}

}
