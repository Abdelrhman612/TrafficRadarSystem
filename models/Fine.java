package models;

public class Fine {
    public double amount;
    public String reason;

    public Fine(double amount, String reason) {
        this.amount = amount;
        this.reason = reason;
    }
}