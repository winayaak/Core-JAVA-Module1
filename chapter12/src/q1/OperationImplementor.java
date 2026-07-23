package q1;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class OperationImplementor implements Operations {
	List<Emp> db = new ArrayList<Emp>();

	@Override
	public void add(List<Emp> emps) {
		// TODO Auto-generated method stub
		db.addAll(emps);
		System.out.println("==added==");
	}

	@Override
	public void update(int id, String name, int salary) {
		// TODO Auto-generated method stub
		Iterator<Emp> iterator = db.iterator();
		while (iterator.hasNext()) {
			Emp emp = (Emp) iterator.next();
			if (emp.getId() == id) {
				emp.setName(name);
				emp.setSalary(salary);
				System.out.println("==updated==");
		
			}
			

		}
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		Iterator<Emp> iterator = db.iterator();
		while (iterator.hasNext()) {
			Emp emp = (Emp) iterator.next();
			if (emp.getId()==id) {
				
			
			iterator.remove();
			System.out.println("==deleted==");
			break;
			}
		}
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
	Iterator<Emp> iterator = db.iterator();
		
		while (iterator.hasNext()) {
			Emp emp = (Emp) iterator.next();
			System.out.println(emp);
		}
	}

	@Override
	public void search(int id) {
		// TODO Auto-generated method stub
		Iterator<Emp> iterator = db.iterator();
		while (iterator.hasNext()) {
			Emp emp = (Emp) iterator.next();
			if (emp.getId() == id) {
				System.out.println("==search==");
				System.out.println(emp);
				
				break;

			}
		}

	}
}
