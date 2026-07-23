package q;

import static java.lang.Math.*;
import static java.lang.System.*;

import java.util.Objects;

class Emp implements Cloneable {
	String name;
	int id;
	int salary;

	public Emp(String name, int id, int salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, name, salary);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Emp other = (Emp) obj;
		return id == other.id && Objects.equals(name, other.name) && salary == other.salary;
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("obj ddeleted...");
	}

}

public class Main {
	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println(sqrt(4));
		int a = 10;
		Integer integer = new Integer(a);
		System.out.println(integer);
		int x = integer;
		System.out.println(x);
		Emp emp = new Emp("vinayak", 1, 10);
		System.out.println(emp);
		Emp emp2 = (Emp) emp.clone();
		System.out.println(emp.equals(emp2));
		System.out.println(emp.getClass().getName());
		emp = null;
		gc();
	}
}
