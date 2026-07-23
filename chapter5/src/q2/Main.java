package q2;

class Bank {
	public double rateofINterest() {
		// TODO Auto-generated method stub
		return 3.0;
	}
}

class Icici extends Bank {
	@Override
	public double rateofINterest() {
		// TODO Auto-generated method stub
		// return super.rateofINterest();
		return 4;
	}
}

class Sbi extends Bank {
	@Override
	public double rateofINterest() {
		// TODO Auto-generated method stub
		// return super.rateofINterest();
		return 5;
	}
}

class Axis extends Bank {
	@Override
	public double rateofINterest() {
		// TODO Auto-generated method stub
		// return super.rateofINterest();
		return 8;
	}
}

public class Main {
	public static void main(String[] args) {
		Bank bank;
		bank = new Bank();
		System.out.println(bank.rateofINterest());
		bank = new Axis();
		System.out.println(bank.rateofINterest());
		bank = new Icici();
		System.out.println(bank.rateofINterest());
	}
}
