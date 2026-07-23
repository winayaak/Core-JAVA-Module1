package q5;


class Accountant {
	public void calsal(double salary) {
		// TODO Auto-generated method stub
		System.out.println("ac1 " + salary);
	}

	public void calsal(double salary, double bonus) {
		// TODO Auto-generated method stub
		System.out.println("acc2 " + (salary + bonus));
	}

	public void calsal(double salary, double bonus, double tax) {
		// TODO Auto-generated method stub
		System.out.println("acc3" + (salary + bonus - tax));
	}
}

class Emp extends Accountant {
	@Override
	public void calsal(double salary) {
		// TODO Auto-generated method stub
		System.out.println("emp1" + (salary));
	}

	@Override
	public void calsal(double salary, double bonus) {
		// TODO Auto-generated method stub
		System.out.println("emp2" + (bonus + salary));
	}

	@Override
	public void calsal(double salary, double bonus, double tax) {
		// TODO Auto-generated method stub
		System.out.println("emp3" + (bonus + salary - tax));
	}

}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.calsal(100);
		emp.calsal(100, 10);
		emp.calsal(100, 0, 10);

		Accountant accountant = new Accountant();
		accountant.calsal(10000);
		accountant.calsal(100, 110);
		accountant.calsal(100, 10, 110);
	}
}
