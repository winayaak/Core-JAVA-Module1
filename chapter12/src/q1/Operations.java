package q1;

import java.util.List;

public interface Operations {
	void add(List<Emp> emps);

	void update(int id, String name, int salary);

	void delete(int id);

	void show();

	void search(int id);
}
