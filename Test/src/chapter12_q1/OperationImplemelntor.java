package chapter12_q1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OperationImplemelntor implements Operations {
	List<Emp> db= new ArrayList<Emp>();
	@Override
	public void add(List<Emp> emps) {
		// TODO Auto-generated method stub
		db.addAll(emps);
		System.out.println("added");
	}
	@Override
	public void update(int id, String name, double salary) {
		// TODO Auto-generated method stub
	Iterator<Emp> iterator= db.iterator();
	while (iterator.hasNext()) {
		Emp emp = (Emp) iterator.next();
		if (emp.getId() == id) {
			emp.setName(name);
			emp.setSalary(salary);
			System.out.println("updated");
			break;
		}
	}
	}
	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
	Iterator<Emp> iterator=db.iterator();
	while (iterator.hasNext()) {
		Emp emp = (Emp) iterator.next();
		if (emp.getId() == id) {
			iterator.remove();
			System.out.println("delete");
			break;
			
		}
	}
	}

	@Override
	public void search(int id) {
		// TODO Auto-generated method stub
	Iterator<Emp> iterator= db.iterator();
	 while (iterator.hasNext()) {
		Emp emp = (Emp) iterator.next();
		if (emp.getId() == id) {
			System.out.println(emp);
			System.out.println("seach");
			
		}
		break;
	}
	}
	@Override
	public void show() {
		// TODO Auto-generated method stub
	Iterator<Emp> iterator=db.iterator();
	while (iterator.hasNext()) {
		Emp emp = (Emp) iterator.next();
		System.out.println(emp);
	}
	}
}
