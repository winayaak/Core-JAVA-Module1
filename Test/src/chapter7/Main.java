package chapter7;

import static java.lang.Math.*;

import java.util.Objects;

class Emp implements Cloneable {
	int id;
	String name;
	double salary;

	public Emp(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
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
		return id == other.id && Objects.equals(name, other.name)
				&& Double.doubleToLongBits(salary) == Double.doubleToLongBits(other.salary);
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("Finalize method... Object Delted...");
	}

	@Override
	protected Object clone() throws CloneNotSupportedException {
		// TODO Auto-generated method stub
		return super.clone();
	}
}

public class Main {
	public static void main(String[] args) throws CloneNotSupportedException {
		System.out.println(sqrt(25));
		int a = 10;
		Integer integer = new Integer(a);
		System.out.println(integer);
		int x = integer;
		System.out.println(x);
		Emp emp = new Emp(1, " Vinayak", 1000);
		System.out.println(emp);
		Emp emp2 = (Emp) emp.clone();
		System.out.println(emp.equals(emp2));
		System.out.println(emp.getClass().getName());
		emp = null;
		System.gc();

	}

}
