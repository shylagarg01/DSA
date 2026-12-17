import java.util.*;
class QueueNode
{
  int data;
  QueueNode next;

  public QueueNode(int data) 
  {
    this.data = data;
  }
}

class QueueLinkedList
{
  public QueueNode front, rear;
  public int size;
  QueueLinkedList(){
      front = null;
      rear = null;
      size = 0;
  }

  /*  Function to EnQueue an element to the Queue */

  public void EnQueue(int data)
  {
      QueueNode temp = new QueueNode(data);
      if(size==0){
          front = temp;
          rear = temp;
      }
      else{
          rear.next = temp;
          rear = temp;
      }
      size++;

  }    

  /*  Function to DeQueue an element from the Queue */
  public int DeQueue()
  {
      if(size==0){
          return -1;
      }
      int element = front.data;
      front = front.next;
      size--;
      return element;
  }    
}
