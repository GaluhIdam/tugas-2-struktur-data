
public class StrukturDataDemo {

    static class StackDemo {
        private int[] stack;
        private int top;

        public StackDemo(int size) {
            stack = new int[size];
            top = -1;
        }

        public void push(int data) {
            if (top == stack.length - 1) {
                System.out.println("Stack penuh!");
                return;
            }
            stack[++top] = data;
            System.out.println("Push: " + data);
        }

        public int pop() {
            if (top == -1) {
                System.out.println("Stack kosong!");
                return -1;
            }
            int value = stack[top--];
            System.out.println("Pop: " + value);
            return value;
        }

        public void printStack() {
            System.out.print("Isi Stack: ");
            for (int i = 0; i <= top; i++) {
                System.out.print(stack[i] + " ");
            }
            System.out.println();
        }
    }

    static class QueueDemo {
        private int[] queue;
        private int front, rear;

        public QueueDemo(int size) {
            queue = new int[size];
            front = 0;
            rear = 0;
        }

        public void enqueue(int data) {
            if (rear == queue.length) {
                System.out.println("Queue penuh!");
                return;
            }
            queue[rear++] = data;
            System.out.println("Enqueue: " + data);
        }

        public int dequeue() {
            if (front == rear) {
                System.out.println("Queue kosong!");
                return -1;
            }
            int value = queue[front++];
            System.out.println("Dequeue: " + value);
            return value;
        }

        public void printQueue() {
            System.out.print("Isi Queue: ");
            for (int i = front; i < rear; i++) {
                System.out.print(queue[i] + " ");
            }
            System.out.println();
        }
    }

    public static void quickSort(int[] arr, int low, int high) {
        if (low < high) {
            int pi = partition(arr, low, high);

            quickSort(arr, low, pi - 1);
            quickSort(arr, pi + 1, high);
        }
    }

    public static int partition(int[] arr, int low, int high) {
        int pivot = arr[high];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                int temp = arr[i];
                arr[i] = arr[j];
                arr[j] = temp;
            }
        }

        int temp = arr[i + 1];
        arr[i + 1] = arr[high];
        arr[high] = temp;

        return i + 1;
    }

    public static void printArray(int[] arr) {
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println();
    }

    // ================= MAIN =================
    public static void main(String[] args) {

        System.out.println("===== STACK (LIFO) =====");
        StackDemo stack = new StackDemo(10);

        int[] dataStack = {10, 20, 30, 40, 50, 60, 70, 80};

        for (int val : dataStack) {
            stack.push(val);
        }

        stack.printStack();

        stack.pop();
        stack.pop();

        stack.printStack();

        System.out.println("\n===== QUEUE (FIFO) =====");
        QueueDemo queue = new QueueDemo(10);

        int[] dataQueue = {1, 2, 3, 4, 5, 6, 7, 8};

        for (int val : dataQueue) {
            queue.enqueue(val);
        }

        queue.printQueue();

        queue.dequeue();
        queue.dequeue();

        queue.printQueue();

        System.out.println("\n===== QUICK SORT =====");
        int[] dataSort = {55, 12, 78, 3, 90, 44, 23, 67};

        System.out.print("Sebelum sorting: ");
        printArray(dataSort);

        quickSort(dataSort, 0, dataSort.length - 1);

        System.out.print("Sesudah sorting: ");
        printArray(dataSort);
    }
}