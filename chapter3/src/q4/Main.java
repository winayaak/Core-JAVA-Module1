package q4;
class Company{
	String name="tom";
	static String cmpname="xyz";
	
	public void calsal(double salary) {
		// TODO Auto-generated method stub
		System.out.println(salary);
	}
}
public class Main {
public static void main(String[] args) {
	Company company=new Company();
	System.out.println(company.name);
	System.out.println(Company.cmpname);
	company.calsal(100);
}
}
