package org.example;

public class Main {

    public static void main(String[] args) throws Exception {
        Barbershop shop = new Barbershop();

        // Start barber
        Thread barberThread = new Thread(new Barber(shop), "Barber-1");
        barberThread.start();

        // Start customers
        for (int i = 0; i < 10; i++) {
            Thread.sleep(100 + (long)(Math.random() * 300));
            Thread t = new Thread(new Customer(shop, i), "Cust-" + i);
            t.start();
        }

        // Optionally wait for barber and all customers to finish
        barberThread.join();
    }
}
