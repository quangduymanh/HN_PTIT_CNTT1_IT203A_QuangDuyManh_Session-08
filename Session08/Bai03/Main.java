package Session08.Bai03;

import Session08.Bai03.command.*;
import Session08.Bai03.device.*;
import Session08.Bai03.remote.RemoteControl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        RemoteControl remote = new RemoteControl();
        Light light = new Light();
        AirConditioner ac = new AirConditioner();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Gan nut 1: Bat den");
            System.out.println("2. Nhan nut 1");
            System.out.println("3. Gan nut 2: Tat den");
            System.out.println("4. Nhan nut 2");
            System.out.println("5. Undo");
            System.out.println("6. Gan nut 3: Set dieu hoa 26");
            System.out.println("7. Nhan nut 3");
            System.out.println("8. Thoat");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    remote.setCommand(1, new LightOnCommand(light));
                    break;

                case 2:
                    remote.pressButton(1);
                    break;

                case 3:
                    remote.setCommand(2, new LightOffCommand(light));
                    break;

                case 4:
                    remote.pressButton(2);
                    break;

                case 5:
                    remote.undo();
                    break;

                case 6:
                    remote.setCommand(3, new ACSetTemperatureCommand(ac, 26));
                    break;

                case 7:
                    remote.pressButton(3);
                    break;

                case 8:
                    System.out.println("Thoat!");
                    return;
            }
        }
    }
}