package q3;

class Emp {
	String name;
	int id;
	int salary;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getSalary() {
		return salary;
	}

	public void setSalary(int salary) {
		this.salary = salary;
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.setId(1);
		emp.setName("vinayak");
		emp.setSalary(1000);
		System.out.println(emp.getId());
		System.out.println(emp.getName());
		System.out.println(emp.getSalary());

	}

}
