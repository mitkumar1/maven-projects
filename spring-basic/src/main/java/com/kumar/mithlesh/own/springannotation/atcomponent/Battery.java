package com.kumar.mithlesh.own.springannotation.atcomponent;

import org.springframework.stereotype.Component;

// by default bean name will be same name as the class name with a lowercase initial - battery
@Component
public class Battery {

    private String name;
    private int capacity; // in mAh
    private boolean charged;

    public Battery() {
        this.name = "DefaultName";
        this.capacity = 1000;
        this.charged = true;
    }

    public Battery(String name, int capacity, boolean charged) {
        this.name = name;
        this.capacity = capacity;
        this.charged = charged;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    public boolean isCharged() {
        return charged;
    }

    public void setCharged(boolean charged) {
        this.charged = charged;
    }

    public String getStatus() {
        return charged ? "Battery is charged" : "Battery is not charged";
    }

    @Override
    public String toString() {
        return "Battery{" +
                "name='" + name + '\'' +
                ", capacity=" + capacity +
                ", charged=" + charged +
                '}';
    }
}
