package assignment_13;

public class DequeExample 
{
	    int[] a = {2, 5, 10, 20};
	    int front = 0, rear = 3;

	    void deleteFront() {
	        if (front > rear)
	            System.out.println("Deque is empty");
	        else
	            System.out.println("Deleted from front: " + a[front++]);
	    }

	    void deleteRear() {
	        if (front > rear)
	            System.out.println("Deque is empty");
	        else
	            System.out.println("Deleted from rear: " + a[rear--]);
	    }

	    public static void main(String[] args) {
	        DequeExample d = new DequeExample();

	        d.deleteFront();
	        d.deleteRear();
	        d.deleteFront();

	        System.out.print("Remaining elements: ");
	        for (int i = d.front; i <= d.rear; i++)
	            System.out.print(d.a[i] + " ");
	    }
	}


