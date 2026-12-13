package Resturant_Order_Management;


import java.util.EmptyStackException;

public class CircularQueue<T> {
    private final static int SIZE = 5;
    private int front, rear, counter;
    private T[] Queue;

    //constructor
    public CircularQueue(){
        this(SIZE);
    }

    public CircularQueue(int capacity){
        front = rear = counter = 0;
        Queue = (T[])(new Object[capacity]);
    }

    // size
    public int size(){
        return counter;
    }

    // isEmpty
    public boolean isEmpty(){
        return counter == 0;
    }

    // enqueue / add
    public void enqueue(T element){
        if(size() == Queue.length){
            throw new EmptyStackException();
        } else {
            Queue[rear] = element;
            rear = (rear + 1) % Queue.length;
            counter++;
        }
    }

    // dequeue
    public T dequeue(){
        if (isEmpty()){
            throw new EmptyStackException();
        }else{
            T result = Queue[front];
            Queue[front] = null;
            front = (front + 1) % Queue.length;
            counter--;
            return result;
        }
    }

    //first / show first element
    public T first(){
        if (isEmpty()){
            throw new EmptyStackException();
        } else{
            return Queue[front];
        }
    }

    // last element
    public T last(){
        if (isEmpty()){
            throw new EmptyStackException();
        }
        int index = (rear - 1 + Queue.length) % Queue.length;
        return Queue[index];
    }



    // display
    public void Display(){
        if (isEmpty()) {
            System.out.println("Queue is empty!");
        }

        int index = front;
        for (int i =0; i< counter; i++){
            System.out.println(Queue[index] + " ");
            index = (index + 1) % Queue.length;
        }
        System.out.println();

    }

    // clear all element
    public void clear(){
        int index = front;
        for(int i = 0; i < counter; i++){
            Queue[index] = null;
            index = (index + 1) % Queue.length;
        }
        front = rear = counter = 0;
    }


    // search an order
    public void search(int id) {

        for (int i = 0; i < counter; i++) {

            int index = (front + i) % Queue.length;

            Order order = (Order) Queue[index];

            if (order.getOrder_id() == id) {
                System.out.println("Order Found: " + order);
                return;
            }
        }

        System.out.println("Order Not Found!");
    }
}
