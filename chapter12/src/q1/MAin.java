package q1;

import java.util.ArrayList;
import java.util.List;

public class MAin {
	public static void main(String[] args) {
		List<Emp> list = new ArrayList<Emp>();
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("tom");
		emp.setSalary(1);

		Emp emp2 = new Emp();
		emp2.setId(2);
		emp2.setName("jerry");
		emp2.setSalary(100);

		Emp emp3 = new Emp();
		emp3.setId(3);
		emp3.setName("Harry");
		emp3.setSalary(1000);

		Emp emp4 = new Emp();
		emp4.setId(4);
		emp4.setName("Simon");
		emp4.setSalary(10000);

		list.add(emp);
		list.add(emp2);
		list.add(emp3);
		list.add(emp4);
		OperationImplementor operationImplementor = new OperationImplementor();

		operationImplementor.add(list);
		// System.out.println("==show==");
		operationImplementor.show();
		operationImplementor.update(1, "yyy", 11);
		operationImplementor.show();
		operationImplementor.delete(1);
		operationImplementor.show();
		operationImplementor.search(2);
		// System.out.println(list);

	}
}
