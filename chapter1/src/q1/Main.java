package q1;
class Emp{
	String name;
	int id;
	int salary;
	String address;
	public Emp(String name, int id, int salary, String address) {
		super();
		this.name = name;
		this.id = id;
		this.salary = salary;
		this.address = address;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", salary=" + salary + ", address=" + address + "]";
	}
	public void displayinfo() {
		// TODO Auto-generated method stub
		System.out.println("name: "+name);
		System.out.println("id: "+id);
		System.out.println("salary"+salary);
	}
	
}
public class Main {
public static void main(String[] args) {
	Emp emp = new Emp("vinayak",1, 10000,"goa");
	System.out.println(emp);
	emp.displayinfo();
}
}
