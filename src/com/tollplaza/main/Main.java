package com.tollplaza.main;

import com.tollplaza.entity.User;
import com.tollplaza.service.Service;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Scanner;

public class Main {

    private static Scanner sc = new Scanner(System.in);
    static Service service = new Service();
    public static void main(String[] args) {
        service.printUsers();
        System.out.println("Enter username:");
        String username = sc.nextLine();
        System.out.println("Enter password:");
        String password = sc.nextLine();

        User user = service.login(username, password);
        if(user!=null && user.getRole().equals("admin")){
            System.out.println("Welcome admin "+user.getUsername());
            admin();
        }
        else if(user!=null && user.getRole().equals("user")){
            System.out.println("Welcome user"+user.getUsername());
            user();
        }
        else{
            System.out.println("Invalid username or password");
        }
    }
    static void admin(){
        boolean flag = true;
        while(flag){
            System.out.println("1.Add new user");
            System.out.println("2.Remove user");
            System.out.println("3.Check Records");
            System.out.println("4.Exit/Logout");
            System.out.println("5.Remove Old Records");

            System.out.println("Enter your choice: ");
            int choice = sc.nextInt();
            sc.nextLine();
            switch(choice){
                case 1: {
                    System.out.println("Enter username:");
                    String username = sc.nextLine();
                    System.out.println("Enter password:");
                    String password = sc.nextLine();
                    System.out.println("Enter role:");
                    String role = sc.nextLine();
                    System.out.println("Enter Phone Number:");
                    String phoneNumber = sc.nextLine();
                    service.addUser(username, password, role, phoneNumber);
                    break;
                }
                case 2: {
                    System.out.println("Enter username:");
                    String username = sc.nextLine();
                    service.removeUser(username);
                    break;
                }
                case 3:{
                    System.out.println("1.Get Record By Date");
                    System.out.println("2.Get All Records");

                    System.out.println("Enter your choice: ");
                    int n = sc.nextInt();
                    sc.nextLine();
                    switch(n){
                        case 1:{
                            System.out.println("Enter date (dd-MM-yyyy): ");
                            String input = sc.nextLine();

                            DateTimeFormatter formatter =
                                    DateTimeFormatter.ofPattern("dd-MM-yyyy");

                            LocalDate date = LocalDate.parse(input, formatter);
                            service.getRecordByDate(date);
                            break;
                        }
                        case 2:{
                            service.getRecords();
                            break;
                        }
                        default:{
                            System.out.println("Invalid choice");
                        }
                    }
                    break;
                }
                case 4:{
                    System.out.println("Thank You");
                    flag = false;
                    break;
                }
                case 5:{
                    service.deleteOldRecords();
                    break;
                }
                default:{
                    System.out.println("Invalid choice");
                }
            }
        }
    }
    static void user(){
        boolean flag = true;
        while(flag){
            System.out.println("1.Enter vehicle");
            System.out.println("2.Calculate Fess");
            System.out.println("3.Report OverLoad");
            System.out.println("4.Exit/Logout");

            System.out.println("Enter your choice: ");

            int choice = sc.nextInt();

            sc.nextLine();

            switch(choice){
                case 1:{
                    System.out.println("Enter vehicleNo");
                    String vehicleNo = sc.nextLine();
                    System.out.println("Enter vehicleType");
                    String vehicleType = sc.nextLine();
                    LocalDateTime time =  LocalDateTime.now();
                    LocalDate date = LocalDate.now();
                    boolean allowance = false;
                    if(service.checkVehicle(vehicleNo,time)){
                        allowance = true;
                    }
                    service.addVehicle(vehicleNo, vehicleType, time);
                    int fees = service.getFees(vehicleType);
                    if(allowance){
                        service.addRecord(date,fees/2);
                    }
                    else{
                        service.addRecord(date,fees);
                    }
                    break;
                }
                case 2:{
                    System.out.println("Enter vehicleType:");
                    String vehicleType = sc.nextLine();
                    int fees = service.getFees(vehicleType);
                    System.out.println(fees);
                    break;
                }
                case 3:{
                    System.out.println("Enter vehicleNo");
                    String vehicleNo = sc.nextLine();
                    System.out.println("Enter vehicleType");
                    String vehicleType = sc.nextLine();
                    LocalDateTime time =  LocalDateTime.now();
                    service.blackList(vehicleNo,vehicleType,time);
                    service.addBlackListedRecord(LocalDate.now());
                    break;
                }
                case 4:{
                    System.out.println("Thank You");
                    flag = false;
                    break;
                }
                default:{
                    System.out.println("Invalid choice");
                }
            }
        }
    }
}
