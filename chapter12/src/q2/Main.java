package q2;

import java.util.HashMap;

public class Main {
public static void main(String[] args) {
	Emp emp=new Emp();
	emp.setId(1);
	emp.setName("jfg");
	emp.setSalary(100);
	
	Emp emp2=new Emp();
	emp2.setId(2);
	emp2.setName("ryf");
	emp2.setSalary(198);
	
	Emp emp3=new Emp();
	emp3.setId(3);
	emp3.setName("dsiu");
	emp3.setSalary(10);
	
	Emp emp4=new Emp();
	emp4.setId(4);
	emp4.setName("jhsd");
	emp4.setSalary(34);
	
	HashMap<Integer, Emp>hashMap=new HashMap<Integer, Emp>();
	hashMap.put(1, emp);
	hashMap.put(2, emp2);
	hashMap.put(3, emp3);
	
	OperationsImplementor operationsImplementor=new OperationsImplementor();
	operationsImplementor.add(hashMap);
	operationsImplementor.show();
	operationsImplementor.update(2, emp4);
	operationsImplementor.show();
	operationsImplementor.delete(1);
	operationsImplementor.show();
	operationsImplementor.search(3);
}
}
