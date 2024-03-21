public class Stack {
    // This Stack class is designed for integer values >= 0
  
    // Instance variables here
    private Node head;
    private int size;
  
    // Constructor
    public Stack() {
  
    }
  
    // Add element to stack
    public void push(int value) {
      Node currentNode = head;

      for (int i = 0; i < size; i++) {
        currentNode = currentNode.getNext();
      }
      
      currentNode.setNext(new Node(value));
    }
  
    // Remove element from stack  
    public int pop() {
      Node currentNode = head;

      for (int i = 0; i < size; i++) {
        currentNode = currentNode.getNext();
      }
      
      int data = currentNode.getData();
      
      return data;
    }
  
    // Get top element
    public int peek() {
  
    }
  
    // Check is stack empty
    public boolean isEmpty() {
  
    }
  
    // Return size stack
    public int size() {
    
    }
  
    // Print stack
    public String toString() {
  
    }
  }