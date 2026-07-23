package chapter6_ProjectIntegration;

import chapter6_Devs.Dev1;
import chapter6_Devs.Dev2;
import chapter6_Devs.Dev3;
import chapter6_Devs.Dev4;

public class Main {
	public static void main(String[] args) {
		Dev1 dev1 = new Dev1();
		dev1.addData();
		Dev2 dev2 = new Dev2();
		dev2.deleteData();
		Dev3 dev3 = new Dev3();
		dev3.updateData();
		Dev4 dev4 = new Dev4();
		dev4.showData();

	}
}
