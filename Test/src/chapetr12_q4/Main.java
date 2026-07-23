package chapetr12_q4;

import java.util.ArrayList;
import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class Main {
public static void main(String[] args) {
	Emp emp=new Emp();
	emp.setId(1);
	emp.setName("vinayakaaa");
	emp.setSalary(100);
	
	Emp emp2=new Emp();
	emp2.setId(2);
	emp2.setName("swayaaam");
	emp2.setSalary(200);
	
	Emp emp3= new Emp();
	emp3.setId(3);
	emp3.setName("aaayush");
	emp3.setSalary(300);
	
	ArrayList<Emp> arrayList=new ArrayList<Emp>();
	arrayList.add(emp);
	arrayList.add(emp2);
	arrayList.add(emp3);
	
	System.out.println("iterator");
	
	Iterator<Emp> iterator= arrayList.iterator();
	while (iterator.hasNext()) {
		Emp emp4 = (Emp) iterator.next();
		System.out.println(emp4);
	}
	
	System.out.println(" ");
	System.out.println("list iterator");
	
	ListIterator<Emp> listIterator=arrayList.listIterator();
	while (listIterator.hasNext()) {
		Emp emp4 = (Emp) listIterator.next();
		System.out.println(emp4);
	}
	
	System.out.println(" ");
	System.out.println("reverse using list iterator");
	
	ListIterator<Emp> listIterator2=arrayList.listIterator(arrayList.size());
	 while (listIterator2.hasPrevious()) {
		Emp emp4 = (Emp) listIterator2.previous();
		System.out.println(emp4);
	}
	 
	 System.out.println(" ");
	 System.out.println(" enumeration ");
	 
	 Vector<Emp> vector= new Vector<Emp>();
	 vector.add(emp);
	 vector.add(emp2);
	 vector.add(emp3);
	 
	 Enumeration<Emp> enumeration= vector.elements();
	 while (enumeration.hasMoreElements()) {
		Emp emp4 = (Emp) enumeration.nextElement();
		System.out.println(emp4);
	}
	 System.out.println(" ");
	 System.out.println("for each");
	 for (Emp emp4 : vector) {
		
		System.out.println(emp4);
	}
}
}
