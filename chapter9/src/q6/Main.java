package q6;
class Outer{
	final int data=10;
	void meth() {
		class Emp{
			void meth1() {
				System.out.println("njkdf");
			}
		}
		Emp emp=new Emp();
		emp.meth1();
		
	}
}
public class Main {
public static void main(String[] args) {
	Outer outer=new Outer();
	outer.meth();
}
}
