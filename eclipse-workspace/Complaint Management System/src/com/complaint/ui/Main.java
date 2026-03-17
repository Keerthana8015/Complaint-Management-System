package com.complaint.ui;

import java.util.Scanner;
import com.complaint.model.User;
import com.complaint.model.Complaint;
import com.complaint.service.UserService;
import com.complaint.service.ComplaintService;
import com.complaint.service.AdminService;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        UserService userService = new UserService();
        ComplaintService complaintService = new ComplaintService();
        AdminService adminService = new AdminService();

        int choice = 0; // initialize choice

        while (choice != 5) {

            System.out.println("\n--- Complaint Management System ---");
            System.out.println("1 Register User");
            System.out.println("2 Add Complaint");
            System.out.println("3 View Complaints");
            System.out.println("4 Update Complaint Status");
            System.out.println("5 Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter User ID: ");
                    int id = sc.nextInt();

                    System.out.print("Enter Name: ");
                    String name = sc.next();

                    System.out.print("Enter Email: ");
                    String email = sc.next();

                    User user = new User(id, name, email);
                    userService.registerUser(user);

                    break;

                case 2:
                	System.out.print("Enter Complaint ID: ");
                	int cid = sc.nextInt();
                	sc.nextLine(); // consume newline

                	System.out.print("Enter Description: ");
                	String desc = sc.nextLine();

                	int uid = 0;
                	while(true) {
                	    try {
                	        System.out.print("Enter User ID: ");
                	        uid = sc.nextInt();
                	        sc.nextLine(); // consume leftover newline
                	        break;
                	    } catch (java.util.InputMismatchException e) {
                	        System.out.println("Invalid input! Please enter a number");
                	        sc.next();
                	    }
                	}

                	Complaint complaint = new Complaint(cid, desc, uid);
                	complaintService.registerComplaint(complaint);

                    break;

                case 3:
                    adminService.viewComplaints();
                    break;

                case 4:
                    System.out.print("Enter Complaint ID: ");
                    int cId = sc.nextInt();

                    System.out.print("Enter Status: ");
                    String status = sc.next();

                    adminService.updateComplaintStatus(cId, status);
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }
        }

        sc.close();
    }
}