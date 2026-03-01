package org.example;

public class Customer implements Runnable {

    private final Barbershop shop;
    private final int id;

    public Customer(Barbershop shop, int id) {
        this.shop = shop;
        this.id = id;
    }

    @Override
    public void run() {
        System.out.println("Customer " + id + " arriving.");
        shop.customerArrives();
        System.out.println("Customer " + id + " leaving.");
    }
}

