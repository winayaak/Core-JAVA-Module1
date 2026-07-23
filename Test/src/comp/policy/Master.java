package comp.policy;

public class Master {
	public double calfinal(Salary salary, Bonus bonus, Tax tax) {
		return salary.calsal(0) + bonus.calbonus(0) - tax.caltax(0);

		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		Master master = new Master();
		System.out.println(master.calfinal(new Salary() {
			@Override
			public double calsal(double salary) {
				// TODO Auto-generated method stub
				return 1000;
			}
		}, new Bonus() {
			@Override 
			public double calbonus(double bonus) {
				// TODO Auto-generated method stub
				return 100;
			}
		}, new Tax() {
			@Override
			public double caltax(double tax) {
				// TODO Auto-generated method stub
				return 10;
			}
		}));

	}
}
