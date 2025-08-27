
package pantaleon;

import java.util.Scanner;


public class Pantaleon {

   
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter hourly wage: ");
        double hourlyWage = sc.nextDouble();

        System.out.print("Enter hours worked: ");
        double hoursWorked = sc.nextDouble();

        double dailyPay = hourlyWage * hoursWorked;

        System.out.printf("Total daily pay: %.2f\n", dailyPay);

        sc.close();
    }
}
    
    

