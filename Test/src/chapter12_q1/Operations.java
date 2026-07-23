package chapter12_q1;

import java.util.List;

public interface Operations {
	void add(List<Emp> emps);

	void update(int id, String name, double salary);

	void delete(int id);

	void search(int id);

	void show();

}
