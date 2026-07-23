package q2;
 
class Emp{
	String name="tom";
	int id=1;
	int salary=1000;
	
	static String cmpname="xyz";
	static String cmpaddress="goa";
	
	public void displayinfo() {
		// TODO Auto-generated method stub
		System.out.println("name"+name);
		System.out.println("id"+id);
		System.out.println("slary"+salary);
		
	}
	public  static void displaycmpinfo() {
		// TODO Auto-generated method stub
		System.out.println("cmp name  "+cmpname);
		System.out.println("cmp address  "+cmpaddress);
	}
}
public class Main {
public static void main(String[] args) {
	Emp emp=new Emp();
	emp.displayinfo();
	Emp.displaycmpinfo();
}
}
