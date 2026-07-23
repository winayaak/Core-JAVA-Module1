package chapter1_q6;

class Address {
	String Add1;
	String Add2;

	@Override
	public String toString() {
		return "Address [Add1=" + Add1 + ", Add2=" + Add2 + "]";
	}

	public Address(String add1, String add2) {
		super();
		Add1 = add1;
		Add2 = add2;
	}

}

class Hobbies {
	String Hobby1;
	String Hobby2;

	@Override
	public String toString() {
		return "Hobbies [Hobby1=" + Hobby1 + ", Hobby2=" + Hobby2 + "]";
	}

	public Hobbies(String hobby1, String hobby2) {
		super();
		Hobby1 = hobby1;
		Hobby2 = hobby2;
	}

}

class Emp {
	Address address;
	Hobbies hobbies;
	int id;
	String name;

	@Override
	public String toString() {
		return "Emp [address=" + address + ", hobbies=" + hobbies + ", id=" + id + ", name=" + name + "]";
	}

	public Emp(Address address, Hobbies hobbies, int id, String name) {
		super();
		this.address = address;
		this.hobbies = hobbies;
		this.id = id;
		this.name = name;
	}

}

public class Main {
	public static void main(String[] args) {
		Address address = new Address("Goa", "Mumbai");
		Hobbies hobbies = new Hobbies("eat", "sleep");
		Emp emp = new Emp(address, hobbies, 1, "vinayak");
		System.out.println(emp.id);
		System.out.println(emp.name);
		System.out.println(emp.address.Add1);
		System.out.println(emp.address.Add2);
		System.out.println(emp.hobbies.Hobby1);
		System.out.println(emp.hobbies.Hobby2);
	}

}
