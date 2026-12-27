package LeetCode;

import java.util.Scanner;

public class TrafficSignal {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the Timer: ");
        int timer = sc.nextInt();

        if (timer == 0) {
            System.out.println("The color is Green");
        } else if (timer == 30) {
            System.out.println("The color is Orange");
        } else if (timer > 30 && timer <= 90) {
            System.out.println("The color is Red");
        } else {
            System.out.println("Invalid");
        }

        sc.close();
    }
}