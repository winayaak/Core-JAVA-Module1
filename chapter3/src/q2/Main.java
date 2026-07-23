package q2;
class Emp{
	String name;
	public Emp(String name, int id, int salary) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
	}
	int id;
	int salary;
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", salary=" + salary + "]";
	}
}
public class Main {
	public static void main(String[] args) {
		Emp emp=new Emp("vinayak", 10111, 1110);
		System.out.println(emp);
	}

}
