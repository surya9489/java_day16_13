package assignment_13;

public class Queue 
{
	    int front = 0, rear = -1, size = 5;
	    int[] q = new int[size];

	    void enqueue(int x) {
	        if (rear == size - 1)
	            System.out.println("Queue Overflow");
	        else
	            q[++rear] = x;
	    }

	    void dequeue() {
	        if (front > rear)
	            System.out.println("Queue Underflow");
	        else
	            System.out.println("Deleted: " + q[front++]);
	    }

	    void peek() {
	        if (front > rear)
	            System.out.println("Queue is empty");
	        else
	            System.out.println("Front element: " + q[front]);
	    }

	    void display() {
	        if (front > rear)
	            System.out.println("Queue is empty");
	        else {
	            for (int i = front; i <= rear; i++)
	                System.out.print(q[i] + " ");
	            System.out.println();
	        }
	    }

	    public static void main(String[] args) {
	        Queue q = new Queue();

	        q.enqueue(10);
	        q.enqueue(20);
	        q.enqueue(30);

	        q.display();
	        q.dequeue();
	        q.peek();
	        q.display();
	    }
	}

	


