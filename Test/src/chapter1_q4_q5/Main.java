package chapter1_q4_q5;

class Accountant {
	public void calsal(int salary) {
		// TODO Auto-generated method stub
		System.out.println("salary 1:- " + salary);
	}

	public void calsal(int salary, double tax) {
		// TODO Auto-generated method stub
		System.out.println("salary 2:- " + (salary - tax));
	}

	public void calsal(int salary, double tax, double bonus) {
		// TODO Auto-generated method stub
		System.out.println("salary 3:- " + (salary - tax + bonus));
	}
}

class Emp extends Accountant {
	@Override
	public void calsal(int salary) {
		// TODO Auto-generated method stub
		System.out.println("Emp 1:- " + salary);
	}

	@Override
	public void calsal(int salary, double tax) {
		// TODO Auto-generated method stub
		System.out.println("Emp 2:- " + (salary - tax));
	}

	@Override
	public void calsal(int salary, double tax, double bonus) {
		// TODO Auto-generated method stub
		System.out.println("Emp 3:- " + (salary - tax + bonus));
	}

}

public class Main {
	public static void main(String[] args) {
		Accountant accountant = new Accountant();
		accountant.calsal(1000);
		accountant.calsal(100, 10);
		accountant.calsal(10000, 110, 1110);

		Emp emp = new Emp();
		emp.calsal(10000);
		emp.calsal(10000, 110);
		emp.calsal(10000, 10, 120);

	}
}
