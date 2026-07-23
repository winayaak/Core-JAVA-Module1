package chapter4_q2;

public class Emp {
	int id;
	String name;
	double salary;

	@Override
	public String toString() {
		return "Emp [id=" + id + ", name=" + name + ", salary=" + salary + "]";
	}

	public Emp(int id, String name, double salary) {
		super();
		this.id = id;
		this.name = name;
		this.salary = salary;
	}

	@Override
	protected void finalize() throws Throwable {
		// TODO Auto-generated method stub
		System.out.println("finalize method...");
	}

	public static void main(String[] args) {
		Emp emp = new Emp(1, "vinayak", 110);
		emp = null;
		System.gc();
	}

}
