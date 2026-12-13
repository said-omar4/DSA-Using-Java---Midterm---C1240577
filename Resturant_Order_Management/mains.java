package Resturant_Order_Management;


import java.util.Scanner;

public class mains {
    static void main() {
        CircularQueue<Order> orders = new CircularQueue<>();

        orders.enqueue(new Order(101, "Ahmed", "Rice", 5.00));
        orders.enqueue(new Order(102, "Amina", "Pizza", 8.00));
        orders.enqueue(new Order(103, "Ali", "Pasta", 6.00));

        // display all orders
        System.out.println("All Orders");
        orders.Display();

        // display first order
        System.out.println("first order");
        System.out.println(orders.first());

        System.out.println();

        // Display last order
        System.out.println("Last Order: " + orders.last());

        System.out.println();

        // Proccess first Order
        System.out.println("Process first order: ");
        System.out.println(orders.dequeue());

        System.out.println();

        // Count pending
        System.out.println("Count Pending orders: " + orders.size());

        System.out.println();

        // Remaining orders
        System.out.println("Remaining Orders: ");
        orders.Display();

        System.out.println();

        // search an order
        Scanner input = new Scanner(System.in);
        System.out.print("Enter search id: ");
        int id = input.nextInt();
        orders.search(id);

        System.out.println();

        // clear all orders
        orders.clear();
        System.out.println("After clear: ");
        System.out.println("Order count: " + orders.size());
    }
}
