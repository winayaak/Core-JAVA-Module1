package q1;

import java.util.InputMismatchException;

public class Main {
	public static void main(String[] args) {
		int num1 = 10, num2 = 0;
		try {
			System.out.println("result: " + (num1 / num2));
		} catch (ArithmeticException e) {
			// TODO: handle exception
			System.out.println(e);
		} catch (InputMismatchException e) {
			// TODO: handle exception
			System.out.println(e);
		} catch (Exception e) {
			// TODO: handle exception
			System.out.println(e);
		} finally {
			System.out.println("ended");
		}

	}
}
