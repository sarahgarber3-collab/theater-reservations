package com.pluralsight;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.Formatter;
import java.util.Scanner;

public class App {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        System.out.print("Please enter your full name: ");
        String name = scan.nextLine();

        System.out.print("Please enter the date you will be coming (MM/dd/yyyy): ");
        String date = scan.nextLine();

        System.out.print("How many tickets would you like: ");
        int tickets = scan.nextInt();

        String[] nameParts = name.trim().split(" ");
        String firstName = nameParts[0];
        String lastName = nameParts[1];

        DateTimeFormatter show = DateTimeFormatter.ofPattern("MM/dd/yyyy");
        LocalDate formattedDate =LocalDate.parse(date, show);

        if (tickets== 1) {
            System.out.println(tickets + " Ticket reserved for " + formattedDate + " under " + lastName + ", " + firstName );

        }
        else {
            System.out.println(tickets + " Tickets reserved for " + formattedDate + " under " + lastName + ", " + firstName );
        }






    }
}
