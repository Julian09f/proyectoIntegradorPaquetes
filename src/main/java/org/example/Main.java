 package org.example;

 import org.example.Controller.PaqueteController;

 import java.util.Scanner;

 public class Main {
    public static void main(String[] args) {

        PaqueteController controller = new PaqueteController();
        Scanner sc = new Scanner(System.in);

        while (true){

            Integer option;
            controller.mostrarMenu();
            option = sc.nextInt();
            controller.mainMenu(option , sc);


        }

    }
}