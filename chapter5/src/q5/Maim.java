package q5;
class Emp{
	public void calsal(double salary) {
		// TODO Auto-generated method stub
		System.out.println(salary);
	}
	public void calsal(double salary,double tax) {
		// TODO Auto-generated method stub
		System.out.println(salary+tax);
	}
	public void calsal(double salary,double tax,double bonus) {
		// TODO Auto-generated method stub
System.out.println(salary+bonus-tax);
	}
}
class Acc extends Emp{
@Override
	public void calsal(double salary) {
		// TODO Auto-generated method stub
	//	super.calsal(salary);
	System.out.println(salary);
	}	
@Override
	public void calsal(double salary, double tax, double bonus) {
		// TODO Auto-generated method stub
	System.out.println(salary+bonus-tax);
	//	super.calsal(salary, tax, bonus);
	}
}
public class Maim {
public static void main(String[] args) {
	Acc acc=new Acc();
	acc.calsal(100);
	acc.calsal(10, 10, 011);
	Emp emp=new Emp();
	emp.calsal(1000);
	emp.calsal(10, 110);
	emp.calsal(1, 110, 1110);
}
}
