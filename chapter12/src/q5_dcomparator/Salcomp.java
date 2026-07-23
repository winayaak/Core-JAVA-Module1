package q5_dcomparator;

import java.util.Comparator;

public class Salcomp implements Comparator<Emp> {
	@Override
	public int compare(Emp o1, Emp o2) {
		if (o1.getSalary()>o2.getSalary()) {
			return -1;
			
		}
		else if (o1.getSalary()<o2.getSalary()) {
			return 1;
			
		}
		else {
			return 0;
		}
		
	}

}
