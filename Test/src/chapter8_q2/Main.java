package chapter8_q2;

public class Main {
public static void divide(int n1, int n2) throws ArithmeticException {
	// TODO Auto-generated method stub
	if (n2==0) {
		throw new ArithmeticException();
		
	}
	else {
		System.out.println(n1/n2);
	}
}
public static void calculator(int n1,int n2,String operations) {
	if (operations.equals("/")) {
		divide(n1, n2);
		
	}
	
	// TODO Auto-generated method stub

}
public static void main(String[] args) {
	try {
		calculator(200, 2, "/");
	} catch (Exception e) {
		// TODO: handle exception
		System.out.println(e);
	}
}
}
