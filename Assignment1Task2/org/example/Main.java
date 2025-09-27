package org.example;

import java.util.Scanner;

public class Main {
    static void main() {
        Scanner sc = new Scanner(System.in);

        //Original Price
        System.out.print("Please enter the original price:");
        double ogPrice = sc.nextDouble();

        //Discount Ratio
        System.out.print("Please enter the discount ratio:");
        double discRatio = sc.nextDouble();

        //Distance
        System.out.print("Please enter the distance:");
        double distance = sc.nextDouble();

        //Discounted Price
        double discPrice = discRatio / 100.0;
        double discFinalPrice = ogPrice - (ogPrice * discPrice);

        //Federal Tax
        double fedTax = discFinalPrice * 0.05;

        //Provincial Tax
        double provTax = discFinalPrice * 0.09975;

        //Deliver Fee
        double delivfee = 0;
        if (distance > 10) {
            double blocks = Math.ceil((distance - 10 ) / 10.0);
            delivfee = (blocks * 3);
        }

        //Final Price
        double finPrice = discFinalPrice + fedTax + provTax + delivfee;
        //Prints
        System.out.printf("\nOriginal Price: %s", ogPrice);
        System.out.printf("\nDiscount Ratio: %s%%" , discRatio);
        System.out.printf("\nDiscounted Price: %.2f", discFinalPrice);
        System.out.printf("\nFederal Tax: %.2f", fedTax);
        System.out.printf("\nProvincial Tax: %.2f", provTax);
        System.out.printf("\nDelivery Fee: %.2f", delivfee);
        System.out.printf("\nFinalPrice: %.2f", finPrice);
    }
}
