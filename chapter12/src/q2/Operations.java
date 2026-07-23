package q2;

import java.util.HashMap;

public interface Operations {
void add(HashMap<Integer, Emp>hashMap);
void update(int id,Emp emp);
void delete(int id);
void show();
void search(int id);

}
