package com.tollplaza.entity;

import java.time.LocalDateTime;
import java.util.Objects;

public class Vehicle {
    String VehicleNo;
    String VehicleType;
    LocalDateTime time;

    public Vehicle(String vehicleNo, String vehicleType, LocalDateTime time) {
        VehicleNo = vehicleNo;
        VehicleType = vehicleType;
        this.time = time;
    }

    public String getVehicleNo() {
        return VehicleNo;
    }

    public void setVehicleNo(String vehicleNo) {
        VehicleNo = vehicleNo;
    }

    public String getVehicleType() {
        return VehicleType;
    }

    public LocalDateTime getTime() {
        return time;
    }



    public void setTime(LocalDateTime time) {
        this.time = time;
    }

    public void setVehicleType(String vehicleType) {
        VehicleType = vehicleType;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Vehicle)) return false;
        Vehicle vehicle = (Vehicle) o;
        return Objects.equals(VehicleNo, vehicle.VehicleNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(VehicleNo);
    }
}
