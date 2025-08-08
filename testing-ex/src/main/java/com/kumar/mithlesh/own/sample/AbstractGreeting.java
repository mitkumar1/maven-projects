package com.kumar.mithlesh.own.sample;

public abstract class AbstractGreeting {

    public String greet() {
        return "Hii.. " + getName() + symbol();
    }

    private String symbol() {
        return "!!";
    }

    protected abstract String getName();
}
