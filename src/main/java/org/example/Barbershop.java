package org.example;

import java.util.concurrent.Semaphore;
import java.util.concurrent.locks.ReentrantLock;

public class Barbershop {

    public static final int N = 3;  // max customers in shop

    private final ReentrantLock mutex = new ReentrantLock();
    private int customers = 0;

    private final Semaphore customer = new Semaphore(1, true);  // rendezvous 1
    private final Semaphore barber   = new Semaphore(1, true);  // rendezvous 1
    private final Semaphore customerDone = new Semaphore(1, true); // rendezvous 2
    private final Semaphore barberDone   = new Semaphore(1, true); // rendezvous 2

    public Barbershop() throws Exception {
        // Initialize semaphores: barber waits for customer
        customer.acquire();      // customer = 0
        barber.acquire();        // barber   = 0
        customerDone.acquire();  // customerDone = 0
        barberDone.acquire();    // barberDone   = 0
    }

    public void customerArrives() {
        mutex.lock();
        if (customers == N) {
            mutex.unlock();
            balk();
            return;
        }
        customers++;
        mutex.unlock();

        // rendezvous 1: wake barber, wait for barber
        customer.release();
        try {
            barber.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        getHairCut();

        // rendezvous 2: say we are done, wait for barber
        customerDone.release();
        try {
            barberDone.acquire();
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return;
        }

        mutex.lock();
        customers--;
        mutex.unlock();
    }

    private void balk() {
        System.out.println("Customer balking: shop is full.");
    }

    private void getHairCut() {
        try {
            System.out.println("Customer: getting hair cut.");
            Thread.sleep(300 + (long)(Math.random() * 700));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }

    public void barberWorks() throws Exception {
        while (!Thread.interrupted()) {
            // Rendezvous 1: wait for customer, then signal ready
            customer.acquire();
            barber.release();

            cutHair();

            // Rendezvous 2: wait for customer to say done, then acknowledge
            customerDone.acquire();
            barberDone.release();
        }
    }

    private void cutHair() {
        try {
            System.out.println("Barber: cutting hair.");
            Thread.sleep(400 + (long)(Math.random() * 600));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
