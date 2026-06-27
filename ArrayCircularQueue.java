public class ArrayCircularQueue {

    private int[] queue;
    private int front;
    private int rear;
    private int size;
    private int capacity;

    public ArrayCircularQueue(int capacity) {
        this.capacity = capacity;
        queue = new int[capacity];
        front = 0;
        rear = -1;
        size = 0;
    }

    public void enqueue(int value) {

        if (size == capacity) {
            System.out.println("Queue Full");
            return;
        }

        rear = (rear + 1) % capacity;
        queue[rear] = value;
        size++;
    }

    public int dequeue() {

        if (size == 0) {
            System.out.println("Queue Empty");
            return -1;
        }

        int item = queue[front];
        front = (front + 1) % capacity;
        size--;

        return item;
    }

    public void display() {

        if (size == 0) {
            System.out.println("Queue Empty");
            return;
        }

        int i = front;

        for (int count = 0; count < size; count++) {
            System.out.print(queue[i] + " ");
            i = (i + 1) % capacity;
        }

        System.out.println();
    }

    public static void main(String[] args) {

        ArrayCircularQueue q = new ArrayCircularQueue(5);

        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);

        q.display();

        q.dequeue();
        q.dequeue();

        q.display();

        q.enqueue(50);
        q.enqueue(60);

        q.display();
    }
}