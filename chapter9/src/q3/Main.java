package q3;

import q3.Outer.Inner;

class Outer{
	private int data=10;
	class Inner{
		void meth() {
			System.out.println("result");
		}
	}
}
public class Main {
public static void main(String[] args) {
	Outer outer=new Outer();
	Outer.Inner inner=outer.new Inner();
	inner.meth();
}
}
