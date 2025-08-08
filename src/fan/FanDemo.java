package fan;

import java.util.ArrayList;
import java.util.Scanner;

public class FanDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Fan> fanArrayList = new ArrayList<>();
        int i = 1;
        while (i <= 180) {
            Fan f = new Fan();
            fanArrayList.add(f);
            i++;
        }
        System.out.println("No of fans in warehouse : " + fanArrayList.size());
        boolean outerRunning = true;
        while (outerRunning) {
            System.out.println("Enter the fan number to test: ");
            int fanSelected = sc.nextInt();
            Fan f1 = fanArrayList.get(fanSelected);
            boolean running = true;

            while (running == true) {
                System.out.println("--Fan Control--");
                System.out.println("1. Switch on the Fan");
                System.out.println("2. Switch off the Fan");
                System.out.println("3. Increase the Fan Speed");
                System.out.println("4. Decrease the Fan Speed");
                System.out.println("5. Select another Fan");
                System.out.println("6. Shut down the Application");
                System.out.println("7. No. of Fans Switched On?");
                System.out.println("8. No. of Fans Switched Off?");
                System.out.println("Enter your Choice");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1 -> {
                        f1.switchOnTheFan();
                    }
                    case 2 -> {
                        f1.switchOfTheFan();
                    }
                    case 3 -> {
                        f1.increase();
                    }
                    case 4 -> {
                        f1.decrease();
                    }
                    case 5 -> {
                        running = false;
                        System.out.println("");
                    }
                    case 6 -> {
                        System.out.println("System Shut Down");
                        outerRunning = false;
                        running = false;
                    }
                    case 7 -> {
                        System.out.println("The no. of Fans Switched On are : " +f1.CountOn);
                    }
                    case 8 -> {
                        System.out.println("The no. of Fans Switched Off are : " +f1.CountOff);
                    }
                }
            }
        }
    }
}
