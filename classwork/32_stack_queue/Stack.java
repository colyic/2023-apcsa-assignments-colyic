public class Stack {
    // This Stack class is designed for integer values >= 0
  
    // Instance variables here
    private Node head;
    private int size;
  
    // Constructor
    public Stack() {
  
    }

    public Node getNode(int index) {
      Node currentNode = head;

      for (int i = 0; i < index; i++) {
        currentNode = currentNode.getNext();
      }

      return currentNode;
    }
  
    // Add element to stack
    public void push(int value) {
      getNode(size - 1).setNext(new Node(value));
      size++;
    }
  
    // Remove element from stack  
    public int pop() {
      Node prevNode = getNode(size - 2);
      Node currentNode = getNode(size - 1);

      prevNode.setNext(null);
      size--;
      
      int data = currentNode.getData();
      return data;
    }
  
    // Get top element
    public int peek() {
      return getNode(size - 1).getData();
    }
  
    // Check is stack empty
    public boolean isEmpty() {
      if (size == 0) {
        return true;
      }
      return false;
    }
  
    // Return size stack
    public int size() {
      return size;
    }
  
    // Print stack
    public String toString() {
      String str = "";
      Node currentNode = head;

      for (int i = 0; i < size - 1; i++) {
        currentNode = currentNode.getNext();
        str += currentNode.toString();
      }
      return str;
    }
  }