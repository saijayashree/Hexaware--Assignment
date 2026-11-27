package Electricity;


import java.util.Scanner;

 class PaymentCalculation {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double electricityCharge = 600;
        double fixedCharge = 50;

        double baseAmount = electricityCharge + fixedCharge;

        System.out.println("1. Late Payment");
        System.out.println("2. Online Payment");
        System.out.println("3. Normal Payment");

        System.out.print("Enter payment type: ");
        int choice = sc.nextInt();

        double surcharge = 0;
        double rebate = 0;

        if (choice == 1) {
            surcharge = baseAmount * 0.05;
        }
        else if (choice == 2) {
            rebate = baseAmount * 0.02;
        }
        else if (choice != 3) {
            System.out.println("Invalid choice");
            
        }

        // Parentheses are evaluated first, followed by multiplication.
        double finalBill = (baseAmount + surcharge) - rebate;

        System.out.println("Base Amount: Rs. " + baseAmount);
        System.out.println("Surcharge: Rs. " + surcharge);
        System.out.println("Rebate: Rs. " + rebate);
        System.out.println("Final Bill: Rs. " + finalBill);

        sc.close();
    }
}
