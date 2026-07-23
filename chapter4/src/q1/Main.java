package q1;

class Adress{
	String add1;
	String add2;
	public Adress(String add1, String add2) {
		super();
		this.add1 = add1;
		this.add2 = add2;
	}
	@Override
	public String toString() {
		return "Adress [add1=" + add1 + ", add2=" + add2 + "]";
	}
}
class Hobbies {
	String hobby1;
	String hobby2;
	public Hobbies(String hobby1, String hobby2) {
		super();
		this.hobby1 = hobby1;
		this.hobby2 = hobby2;
	}
	@Override
	public String toString() {
		return "Hobbies [hobby1=" + hobby1 + ", hobby2=" + hobby2 + "]";
	}
}
class Emp{
	String name;
	int id;
	Adress adress;
	Hobbies hobbies;
	public Emp(String name, int id, Adress adress, Hobbies hobbies) {
		super();
		this.name = name;
		this.id = id;
		this.adress = adress;
		this.hobbies = hobbies;
	}
	@Override
	public String toString() {
		return "Emp [name=" + name + ", id=" + id + ", adress=" + adress + ", hobbies=" + hobbies + "]";
	}
	
}
public class Main {
	public static void main(String[] args) {
		Adress adress=new Adress("mumbai","goa");
		Hobbies hobbies=new Hobbies("eat","sleep");
		Emp emp=new Emp("tom", 10, adress, hobbies);
		System.out.println(emp);
		System.out.println(emp.adress.add1);
		
	}

}
