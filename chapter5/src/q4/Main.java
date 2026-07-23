package q4;

class Ceo {
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("rules");
	}
}

class Manager extends Ceo {
	@Override
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("manager rules");
		// super.rules();
	}
}

class Emp extends Manager {
	@Override
	public void rules() {
		// TODO Auto-generated method stub
		System.out.println("emp rules");
		// super.rules();
	}
	
		}
		class Accountant extends Manager{
			@Override
			public void rules() {
				// TODO Auto-generated method stub
			//	super.rules();
			System.out.println("rules");
	}

}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.rules();
		Ceo ceo = new Ceo();
		ceo.rules();
		Manager manager = new Manager();
		manager.rules();
		Accountant accountant=new Accountant();
		accountant.rules();
		
	}
}
