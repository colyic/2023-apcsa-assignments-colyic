public class Queue {
    // This Queue class is designed for integer values >= 0
    
    // Place private instance variables here 
    private Node head;
    private int size;
  
    // Place constructors here
    public Queue() {
  
    }

    public Node getNode(int index) {
      Node currentNode = head;

      for (int i = 0; i < index; i++) {
        currentNode = currentNode.getNext();
      }

      return currentNode;
    }
    
    // Enqueue a new value to the queue
    public void enqueue(int value) {
      getNode(size - 1).setNext(new Node(value));
      size++;
    }
  
    // Dequeue a value from the queue
    public int dequeue() {
      int value = head.getData();

      head = head.getNext();
      size--;

      return value;
    }
  
    // Return the front/top
    public int peek() {
      return head.getData();
    }
  
    // Check is queue is empty
    public boolean isEmpty() {
      if (size == 0) {
        return true;
      }
      return false;
    }
  
    // Return queue size
    public int size() {
      return size;
    }
    
    // Print queue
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