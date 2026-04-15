package com.pluralsight;

import java.util.Scanner;

public class CellPhoneApplication {
    static void main() {

        Scanner scanner = new Scanner(System.in);

        CellPhone phone = new CellPhone();

        System.out.print("What is the serial number? ");
        phone.setSerialNumber(scanner.nextInt());
        scanner.nextLine();

        System.out.print("What model is the phone? ");
        phone.setModel(scanner.nextLine());

        System.out.print("Who is the carrier? ");
        phone.setCarrier(scanner.nextLine());

        System.out.print("What is the phone number? ");
        phone.setPhoneNumber(scanner.nextLine());

        System.out.print("Who is the owner of the phone? ");
        phone.setOwner(scanner.nextLine());

        System.out.println();

        System.out.printf("Serial Number: %s\n",phone.getSerialNumber());
        System.out.printf("Model: %s\n",phone.getModel());
        System.out.printf("Carrier: %s\n",phone.getCarrier());
        System.out.printf("Phone Number: %s\n",phone.getPhoneNumber());
        System.out.printf("Owner: %s\n",phone.getOwner());

    }
}
