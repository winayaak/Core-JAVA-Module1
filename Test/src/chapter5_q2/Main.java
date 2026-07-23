package chapter5_q2;

class Bank {
	public double roi() {
		// TODO Auto-generated method stub
		return 3.0;
	}
}

class Icici extends Bank {
	@Override
	public double roi() {
		// TODO Auto-generated method stub
		return 4.0;
	}
}

class Sbi extends Bank {
	@Override
	public double roi() {
		// TODO Auto-generated method stub
		return 5;
	}
}

class Axis extends Bank {
	@Override
	public double roi() {
		// TODO Auto-generated method stub
		return 5;
	}
}

public class Main {
	public static void main(String[] args) {
		Bank bank;
		bank = new Bank();
		System.out.println(bank.roi());
		bank = new Icici();
		System.out.println(bank.roi());
		bank = new Axis();
		System.out.println(bank.roi());
		bank = new Sbi();
		System.out.println(bank.roi());
	}
}
