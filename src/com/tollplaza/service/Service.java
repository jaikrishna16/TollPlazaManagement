package com.tollplaza.service;

import com.tollplaza.entity.User;
import com.tollplaza.entity.Vehicle;
import com.tollplaza.repository.RecordsRepository;
import com.tollplaza.repository.UserRepository;
import com.tollplaza.repository.VehicleRepository;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.Date;

public class Service {

    static UserRepository userRepository = new UserRepository();
    static VehicleRepository vehicleRepository = new VehicleRepository();
    static RecordsRepository recordsRepository = new RecordsRepository();

    public static void printUsers(){
        userRepository.printUsers();
    }

    public static User login(String username, String password){
        return userRepository.Login(username,password);
    }

    public static void addUser(String username,String password,String role,String phoneNumber){
        userRepository.addUser(username,password,role,phoneNumber);
    }

    public static void removeUser(String username){
        userRepository.removeUser(username);
    }
    public static void deleteOldRecords(){
        vehicleRepository.deleteOldRecords();
    }
    public static int getFees(String vehicleType){
        return vehicleRepository.feeChart(vehicleType);
    }

    public static void addVehicle(String vehicleNo, String vehicleType, LocalDateTime time){
        vehicleRepository.addVehicle(vehicleNo,vehicleType,time);
    }
    public static void blackList(String vehicleNo, String vehicleType, LocalDateTime time){
        vehicleRepository.blackListVehicle(vehicleNo,vehicleType,time);
    }
    public static boolean checkVehicle(String vehicleNo, LocalDateTime time){
        return vehicleRepository.vehicleCrossedToday(vehicleNo,time);
    }
    public static void getRecords(){
        recordsRepository.getRecords();
    }
    public static void getRecordByDate(LocalDate date){
        recordsRepository.getRecord(date);
    }
    public static void addRecord(LocalDate date,int fees){
        recordsRepository.addRecord(date,fees);
    }
    public static void addBlackListedRecord(LocalDate date){
        recordsRepository.addBlackListedRecord(date);
    }
}
