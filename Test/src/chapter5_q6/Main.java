package chapter5_q6;

class Ceo {
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("CEO Rules..");
	}
}

class Manager extends Ceo {
	@Override
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("Manager Rules..");
	}
}

class Accountant extends Manager {
	@Override
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("Accountant Rules..");
	}
}

class Emp extends Manager {
	@Override
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("Emp Rules..");
	}
}

public class Main {
	public static void main(String[] args) {
		Ceo ceo = new Ceo();
		ceo.rules();

		Manager manager = new Manager();
		manager.rules();

		Accountant accountant = new Accountant();
		accountant.rules();

		Emp emp = new Emp();
		emp.rules();

	}
}
