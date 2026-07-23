package project_integration;

import devs.Dev1;
import devs.Dev2;
import devs.Dev3;
import devs.Dev4;

public class Main {
	public static void main(String[] args) {
		Main main = new Main();
		Dev1 dev1 = new Dev1();
		dev1.addData();
		Dev2 dev2 = new Dev2();
		dev2.updateData();
		Dev3 dev3 = new Dev3();
		dev3.delteData();
		Dev4 dev4 = new Dev4();
		dev4.showData();
	}
}
