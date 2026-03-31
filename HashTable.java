package dsaProject2;

public class HashTable {
    int[] table;
    int capacity;

    HashTable(int cap) {
        capacity = cap;
        table = new int[capacity];
    }

    int hash(int key) {
        return key % capacity;
    }

    void insert(int number) {
        int idx = hash(number);
        int start = idx;
        while (table[idx] != 0) {
            idx = (idx + 1) % capacity;
            if (idx == start) {
                System.out.println("Hash table full!");
                return;
            }
        }
        table[idx] = number;
    }

    int search(int num) {
        int idx = hash(num);
        int start = idx;
        while (table[idx] != 0) {
            if (table[idx] == num) 
            	{
            	return table[idx];
            	}
            idx = (idx + 1) % capacity;
            if (idx == start) break;
        }
        return -1;
    }
}

