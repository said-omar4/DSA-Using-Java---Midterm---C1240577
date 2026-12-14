package Resturant_Order_Management;


import java.util.Scanner;

public class mains {
    static void main() {
        CircularQueue<Order> orders = new CircularQueue<>();

        orders.enqueue(new Order(101, "Ahmed", "Rice", 5.00));
        orders.enqueue(new Order(102, "Amina", "Pizza", 8.00));
        orders.enqueue(new Order(103, "Ali", "Pasta", 6.00));

        Scanner input = new Scanner(System.in);
        int choose;

        do {
//        System.out.println("Which action do you need: ");
            System.out.println("1. Display All orders: ");
            System.out.println("2.  Display First Order: ");
            System.out.println("3. Display Last Order: ");
            System.out.println("4. Process First Order: ");
            System.out.println("5. Count Pending: ");
            System.out.println("6. Remaining order: ");
            System.out.println("7. Search an Order: ");
            System.out.println("8. Clear All Orders: ");
            System.out.println("0. Exit");
            System.out.println();

            System.out.print("Which action do you need: ");
            choose = input.nextInt();

            System.out.println();

            if (choose == 1){
                // display all orders
                System.out.println("All Orders");
                orders.Display();
            } else if (choose == 2){
                // display first order
                System.out.println("first order");
                System.out.println(orders.first());
            } else if (choose == 3){
                // Display last order
                System.out.println("Last Order: " + orders.last());

            } else if (choose == 4){
                // Proccess first Order
                System.out.println("Process first order: ");
                System.out.println(orders.dequeue());
            } else if (choose == 5){
                // Count pending
                System.out.println("Count Pending orders: " + orders.size());
            } else if (choose == 6){
                // Remaining orders
                System.out.println("Remaining Orders: ");
                orders.Display();
            } else if(choose == 7){
                // search an order
                System.out.print("Enter search id: ");
                int id = input.nextInt();
                orders.search(id);
            } else if (choose == 8){
                // clear all orders
                orders.clear();
                System.out.println("After clear: ");
                System.out.println("Remaining Orders: ");
            } else if (choose == 0) {
                System.out.println("Exit");
            }
        } while (choose != 0);



    }
}
