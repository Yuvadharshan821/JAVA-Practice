import java.util.*;

@SuppressWarnings("unchecked")
class HashCode {
    private LinkedList<Integer>[] table;
    private int size = 10;

    public HashCode() {
        table = new LinkedList[size];
        for (int i = 0; i < size; i++) {
            table[i] = new LinkedList<>();
        }
    }

    public int hashfunction(int data) {
        return data % size;
    }

    public void insert(int data) {
        int index = hashfunction(data);
        table[index].add(data);
    }

    public void display() {
        for (int i = 0; i < size; i++) {
            System.out.print(i + ": ");
            for (int val : table[i]) {
                System.out.print(val + " ");
            }
            System.out.println();
        }
    }

    public String search(int key) {
        int index = hashfunction(key);
        if (table[index].contains(key)) {
            return "Data is found";
        }
        return "Data is not found";
    }

    public void delete(int key) {
        int index = hashfunction(key);
        table[index].remove((Integer) key);
    }
}

public class Hash {
    public static void main(String[] args) {
        HashCode map = new HashCode();
        map.insert(10);
        map.insert(20);
        map.insert(35);
        map.insert(25);
        map.insert(30);
        map.insert(25);
        map.insert(35);
        map.insert(40);
        map.insert(50);

        map.display();
        System.out.println(map.search(10));
        map.delete(10);
        map.display();
    }
}
