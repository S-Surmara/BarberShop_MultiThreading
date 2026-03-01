package org.example;

public class Barber implements Runnable {

    private final Barbershop shop;

    public Barber(Barbershop shop) {
        this.shop = shop;
    }

    @Override
    public void run() {
        try {
            shop.barberWorks();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

