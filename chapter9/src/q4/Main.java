package q4;
class Outer{
	private int data=10;
	 static class Inner{
		  static void meth() {
			 System.out.println("eesk");
		 }
	 }
}
public class Main {
public static void main(String[] args) {
	Outer outer=new Outer();
	Outer.Inner inner=new Outer.Inner();
	inner.meth();
}
}
