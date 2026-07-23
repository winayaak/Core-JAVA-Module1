package q2;

public class Main {
	public static void divide(int n1,int n2) throws ArithmeticException {
		// TODO Auto-generated method stub
		if (n2==0) {
			throw new ArithmeticException();
		}
		else {
			System.out.println(n1/n2);
		}
		
	}

	public static void calaculator(int n1, int n2, String operation) {
		// TODO Auto-generated method stub
		if (operation.equals("/")) {
			divide(n1, n2);
		}
	}

	public static void main(String[] args) {
		try {
			calaculator(10, 0, "/");
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		}
	}
}
