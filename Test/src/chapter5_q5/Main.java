package chapter5_q5;

class Project {
	String task1 = "task1...";
	String task2 = "task2...";

	public Project() {
		// TODO Auto-generated constructor stub
		System.out.println("project..");
	}

	public void displaytask() {
		// TODO Auto-generated method stub
		System.out.println("displaying task from method...");
	}
}

class Emp extends Project {
	String name;
	int id;

	public Emp(String name, int id) {
		super();
		this.name = name;
		this.id = id;
	}

	public void settaskstatus() {
		// TODO Auto-generated method stub
		System.out.println("1:- " + super.task1);
		System.out.println("2:- " + super.task2);
		super.displaytask();
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp("vinayak", 100);
		emp.settaskstatus();
	}
}
