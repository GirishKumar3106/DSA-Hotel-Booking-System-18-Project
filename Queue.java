package dsaProject2;


public class Queue {
    Record[] arr;
    int front, rear, capacity;

    Queue(int size) {
        capacity = size;
        arr = new Record[size];
        front = rear = -1;
    }

    boolean isFull() {
        return (rear + 1) % capacity == front;
    }

    boolean isEmpty() {
        return front == -1;
    }

    void enqueue(Record r) {
        if (isFull()) {
            System.out.println("Queue full! Switching to circular handling.");
            return;
        }
        if (isEmpty()) {
            front = rear = 0;
        } else {
            rear = (rear + 1) % capacity;
        }
        arr[rear] = r;
    }

    Record dequeue() {
        if (isEmpty()) {
            System.out.println("Queue empty!");
            return null;
        }
        Record r = arr[front];
        if (front == rear) { 
            front = rear = -1;
        } else {
            front = (front + 1) % capacity;
        }
        return r;
    }
}



