package assignment_13;

public class Deque 
{
	
	    int[] dq = new int[5];
	    int front = -1, rear = -1;

	    void insertFront(int x) {
	        if (front == 0)
	            System.out.println("Front insert not possible");
	        else {
	            if (front == -1)
	                front = rear = 0;
	            else
	                front--;
	            dq[front] = x;
	        }
	    }

	    void insertRear(int x) {
	        if (rear == 4)
	            System.out.println("Rear insert not possible");
	        else {
	            if (rear == -1)
	                front = rear = 0;
	            else
	                rear++;
	            dq[rear] = x;
	        }
	    }

	    void display() {
	        for (int i = front; i <= rear; i++)
	            System.out.print(dq[i] + " ");
	    }

	    public static void main(String[] args) {
	        Deque d = new Deque();

	        d.insertRear(10);
	        d.insertRear(20);
	        d.insertFront(5);
	        d.insertFront(2);

	        d.display();
	    }
	}


