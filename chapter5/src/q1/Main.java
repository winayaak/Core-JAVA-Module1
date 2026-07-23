package q1;

final class Emp {
	final String name = "vinayak";

	public final void displayinfo() {
		// TODO Auto-generated method stub
		System.out.println("NAme:" + name);
	}
}

public class Main {
	public static void main(String[] args) {
		Emp emp = new Emp();
		emp.displayinfo();
	}

}
