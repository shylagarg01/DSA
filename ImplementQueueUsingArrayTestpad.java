import java.util.*;
class QueueArray
{
  static int SIZE=100;
  static int front=-1;
  static int rear=-1;
  static int currSize = 0;
  static int array[]=new int[SIZE];
  QueueArray()
  {
    currSize=0;
    front=rear=-1;
  }
  // Method to add an item to the queue.
  void enqueue(int item)
  {
      if(currSize==SIZE){
          return;
      }
      if(currSize==0){
          front++;
          rear++;
          array[rear] = item;
          currSize++;
      } else{
          rear = (rear+1)%SIZE;
          array[rear] = item;
          currSize++;
      }
  }
  // Method to remove an item from queue.
  int dequeue()
  {
      if(currSize==0){
          return -1;
      }
      int el = array[front];
      if(currSize==1){
          front = rear = -1;
          currSize--;
          return el;
      } else{
          front = (front+1)%SIZE;   
          currSize--;
          return el;
      }
  }
}
