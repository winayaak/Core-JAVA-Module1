package comp.policy;

public class Master {
	public double calFinal(Salary salary, Bonus bonus, Tax tax) {
		return salary.calSal(0) + bonus.calBonus(0) - tax.calTax(0);
		// TODO Auto-generated method stub

	}

	public static void main(String[] args) {
		Master master = new Master();
		System.out.println(master.calFinal(new Salary() {
			@Override
			public double calSal(double salary) {
				// TODO Auto-generated method stub
				return 1000;
			}
		}, new Bonus() {
			@Override
			public double calBonus(double bonus) {
				// TODO Auto-generated method stub
				return 100;
			}
		}, new Tax() {
			@Override
			public double calTax(double tax) {
				// TODO Auto-generated method stub
				return 10;
			}
		}));
	}

}
