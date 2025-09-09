package org.example;

public class Discount {
    private double percentage;

    public Discount(double percentage){
        this.percentage = percentage / 100;
    }

    public int calculateDiscount(int price){
        return (int) (price * percentage);
    }
    public double getPercentage(){
        return percentage;
    }
}
