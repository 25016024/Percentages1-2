/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package percentages.percentages2;

/**
 *
 * @author 25016024
 */
import java.util.Scanner;

public class Percentages2 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        
        System.out.print("Enter the first double value: ");
        double num1 = input.nextDouble();

        System.out.print("Enter the second double value: ");
        double num2 = input.nextDouble();

        
        computePercent(num1, num2);

        
        computePercent(num2, num1);
        
        
        input.close();
    }

    
    public static void computePercent(double first, double second) {
        double percentage = (first / second) * 100;
        System.out.println(first + " is " + percentage + " percent of " + second);
    }
}
