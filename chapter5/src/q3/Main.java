package q3;

class Project {
	String task1 = "aaa";
	String task2 = "bbb";

	public Project() {
		System.out.println("project manager...");
		// TODO Auto-generated constructor stub
	}

	public void gettaskstatus() {
		// TODO Auto-generated method stub
		System.out.println("task...");
	}
}

class Emp extends Project {
	String name;
	int id;

	public void settaskstaus() {
		// TODO Auto-generated method stub
		System.out.println("task1=" + super.task1);
		System.out.println("task2=" + super.task2);
		super.gettaskstatus();
	}

	public Emp(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp("vinayak", 10);
		emp.settaskstaus();
	}
}
