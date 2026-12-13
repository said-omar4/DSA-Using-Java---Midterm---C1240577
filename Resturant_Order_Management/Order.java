package Resturant_Order_Management;

public class Order {
    private int order_id;
    private String customer_name;
    private String food_name;
    private double price;

    public Order(int order_id, String customer_name, String food_name, double price){
        this.order_id = order_id;
        this.customer_name = customer_name;
        this.food_name = food_name;
        this.price = price;
    }

    public int getOrder_id() {
        return order_id;
    }

    public String getCustomer_name() {
        return customer_name;
    }

    public String getFood_name() {
        return food_name;
    }

    public double getPrice() {
        return price;
    }

    @Override
    public String toString() {
        return "Order ID: " + order_id +
                ", Customer Name: " + customer_name +
                ", Food: " + food_name +
                ", Price: " + price;
    }
}
