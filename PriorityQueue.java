package dsaProject2;


public class PriorityQueue {
    Record[] heap;
    int size;

    PriorityQueue(int capacity) {
        heap = new Record[capacity];
        size = 0;
    }

    void insert(Record r) {
        if (size == heap.length) {
            System.out.println("Priority queue full!");
            return;
        }
        heap[size] = r;
        int i = size;
        size++;
        while (i != 0 && heap[parent(i)].urgent == false && heap[i].urgent == true) {
            Record temp = heap[i];
            heap[i] = heap[parent(i)];
            heap[parent(i)] = temp;
            i = parent(i);
        }
    }
    
    Record remove() {
        if (size == 0) {
            System.out.println("Priority queue empty!");
            return null;
        }
        Record r = heap[0];
        heap[0] = heap[size - 1];
        size--;
        heapify(0);
        return r;
    }
    
    void heapify(int i) {
        int left = 2 * i + 1;
        int right = 2 * i + 2;
        int largest = i;

        if (left < size && heap[left].urgent && !heap[largest].urgent) {
        	largest = left;
        }
        if (right < size && heap[right].urgent && !heap[largest].urgent) {
        	largest = right;
        }

        if (largest != i) {
            Record temp = heap[i];
            heap[i] = heap[largest];
            heap[largest] = temp;
            heapify(largest);
        }
    }

    int parent(int i) {
        return (i - 1) / 2;
    }
}
    
