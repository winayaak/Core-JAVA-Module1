package chapter12_q1;

import java.util.ArrayList;
import java.util.List;

public class Main {
	public static void main(String[] args) {

		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("vinayak");
		emp.setSalary(28);

		Emp emp2 = new Emp();
		emp2.setId(2);
		emp2.setName("swayam");
		emp2.setSalary(354);

		Emp emp3 = new Emp();
		emp3.setId(3);
		emp3.setName("ayush");
		emp3.setSalary(45);

		List<Emp> list = new ArrayList<Emp>();

		list.add(emp);
		list.add(emp2);
		list.add(emp3);

		OperationImplemelntor operationImplemelntor = new OperationImplemelntor();

		operationImplemelntor.add(list);
		operationImplemelntor.show();
		operationImplemelntor.update(2, "tom", 111110);
		operationImplemelntor.show();
		operationImplemelntor.delete(3);
		operationImplemelntor.show();
		operationImplemelntor.search(3);

	}
}
