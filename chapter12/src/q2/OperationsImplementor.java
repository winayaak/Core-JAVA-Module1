package q2;

import java.util.HashMap;
import java.util.Map;

public class OperationsImplementor implements Operations {
	HashMap<Integer, Emp> db = new HashMap<Integer, Emp>();

	@Override
	public void add(HashMap<Integer, Emp> hashMap) {
		// TODO Auto-generated method stub
		db.putAll(hashMap);
		System.out.println("added..");
	}

	@Override
	public void delete(int id) {
		// TODO Auto-generated method stub
		for (Map.Entry<Integer, Emp> entry : db.entrySet()) {
			Integer key = entry.getKey();
			Emp val = entry.getValue();
			if (key == id) {
				db.remove(key);
				System.out.println("Delted...");
				break;

			}

		}
	}

	@Override
	public void update(int id, Emp emp) {
		// TODO Auto-generated method stub
		for (Map.Entry<Integer, Emp> entry : db.entrySet()) {
			Integer key = entry.getKey();
			// Emp val = entry.getValue();
			if (key == id) {
				db.replace(key, emp);
				System.out.println("updated");

			}

		}
	}

	@Override
	public void search(int id) {
		// TODO Auto-generated method stub
		for (Map.Entry<Integer, Emp> entry : db.entrySet()) {
			Integer key = entry.getKey();
			Emp val = entry.getValue();
			if (key == id) {
				System.out.println("search");
				System.out.println(val);

			}
		}
	}

	@Override
	public void show() {
		// TODO Auto-generated method stub
		for (Map.Entry<Integer, Emp> entry : db.entrySet()) {
			Integer key = entry.getKey();
			Emp val = entry.getValue();
			System.out.println(key + " - " + val);
		}
	}
}
