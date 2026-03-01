package com.tollplaza.entity;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Objects;

public class Records {
    LocalDate date;
    int amountCollected;
    int vehiclesCrossed;
    int blackListed;

    public Records(LocalDate date, int amountCollected, int vehiclesCrossed, int blackListed) {
        this.date = date;
        this.amountCollected = amountCollected;
        this.vehiclesCrossed = vehiclesCrossed;
        this.blackListed = blackListed;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public int getAmountCollected() {
        return amountCollected;
    }

    public void setAmountCollected(int amountCollected) {
        this.amountCollected = amountCollected;
    }

    public int getVehiclesCrossed() {
        return vehiclesCrossed;
    }

    public void setVehiclesCrossed(int vehiclesCrossed) {
        this.vehiclesCrossed = vehiclesCrossed;
    }

    public int getBlackListed() {
        return blackListed;
    }

    public void setBlackListed(int blackListed) {
        this.blackListed = blackListed;
    }

    @Override
    public String toString() {
        return "Records{" +
                "date=" + date +
                ", amountCollected=" + amountCollected +
                ", vehiclesCrossed=" + vehiclesCrossed +
                ", blackListed=" + blackListed +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Records records = (Records) o;
        return amountCollected == records.amountCollected && vehiclesCrossed == records.vehiclesCrossed && blackListed == records.blackListed && Objects.equals(date, records.date);
    }

    @Override
    public int hashCode() {
        return Objects.hash(date, amountCollected, vehiclesCrossed, blackListed);
    }
}
