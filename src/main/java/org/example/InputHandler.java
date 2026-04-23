package org.example;
import java.util.Scanner;
public class InputHandler {
    private static final Scanner scanner = new Scanner(System.in);

    public static  int getNumber(String message){
        while(true){
            System.out.print(message);
            try {
                return Integer.parseInt(scanner.nextLine());
            } catch (Exception e){
                System.out.println("Invalid input. Enter a number. ");
            }
        }
    }
}
