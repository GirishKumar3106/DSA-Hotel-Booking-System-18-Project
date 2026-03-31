package dsaProject2;


public class Stack {
    Record[] arr;
    int top;

    Stack(int size) {
        arr = new Record[size];
        top = -1;
    }

    void push(Record r) {
        if (top == arr.length - 1) {
            System.out.println("Stack full!");
            return;
        }
        arr[++top] = r;
    }

    Record pop() {
        if (top == -1) {
            System.out.println("Nothing to undo!");
            return null;
        }
        return arr[top--];
    }
}
