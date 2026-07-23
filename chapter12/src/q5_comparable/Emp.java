package q5_comparable;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;

public class Emp implements Comparable<Emp> {
	private int id;
	private String name;
	private int salary;

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	@Override
	public int compareTo(Emp o) {
		if (this.id > o.id) {
			return -1;

		} else if (this.id < o.id) {
			return 1;
		} else {
			return 0;
		}
	}

	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("jfg");
		emp.setSalary(100);

		Emp emp2 = new Emp();
		emp2.setId(2);
		emp2.setName("ryf");
		emp2.setSalary(198);

		Emp emp3 = new Emp();
		emp3.setId(3);
		emp3.setName("dsiu");
		emp3.setSalary(10);

		Emp emp4 = new Emp();
		emp4.setId(4);
		emp4.setName("jhsd");
		emp4.setSalary(34);

		ArrayList<Emp> arrayList = new ArrayList<Emp>();
		arrayList.add(emp);
		arrayList.add(emp2);
		arrayList.add(emp3);
		arrayList.add(emp4);
		System.out.println("before sorting...");
		Iterator<Emp> iterator = arrayList.iterator();
		while (iterator.hasNext()) {
			Emp emp5 = (Emp) iterator.next();
			System.out.println(emp5);

		}

		System.out.println("after sorting...");
		Collections.sort(arrayList);
		Iterator<Emp> iterator2 = arrayList.iterator();
		while (iterator2.hasNext()) {
			Emp emp5 = (Emp) iterator2.next();
			System.out.println(emp5);
		}

	}

}
