package q4;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

import q2.Emp;

public class Main {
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
		
		System.out.println("==Iterator==");

		Iterator<Emp> iterator = arrayList.iterator();
		while (iterator.hasNext()) {
			Emp emp5 = (Emp) iterator.next();
			System.out.println(emp5);
		}
		System.out.println(" ");
		System.out.println("==List Iterator==");
		ListIterator<Emp> iterator2 = arrayList.listIterator();
		while (iterator2.hasNext()) {
			Emp emp5 = (Emp) iterator2.next();
			System.out.println(emp5);
		}
		System.out.println(" ");
		System.out.println("==Reverse using List Iterator==");
		ListIterator<Emp> iterator3 = arrayList.listIterator(arrayList.size());
		while (iterator3.hasPrevious()) {
			Emp emp5 = (Emp) iterator3.previous();
			System.out.println(emp5);

		}

		System.out.println(" ");
		System.out.println("==Enumeration==");

		Vector<Emp> vector = new Vector<Emp>();
		vector.add(emp);
		vector.add(emp2);
		vector.add(emp3);
		vector.add(emp4);

		Enumeration<Emp> enumeration = vector.elements();
		while (enumeration.hasMoreElements()) {
			Emp emp5 = (Emp) enumeration.nextElement();
			System.out.println(emp5);
		}

		System.out.println(" ");
		System.out.println("==For Each==");
		for (Emp emp5 : vector) {
			System.out.println(emp5);
		}
	}
}
