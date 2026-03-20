package Session08.Bai04;

import Session08.Bai04.observer.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        TemperatureSensor sensor = new TemperatureSensor();
        Fan fan = new Fan();
        Humidifier humidifier = new Humidifier();

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Dang ky quat & may tao am");
            System.out.println("2. Set nhiet do");
            System.out.println("3. Thoat");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sensor.attach(fan);
                    sensor.attach(humidifier);
                    fan.register();
                    humidifier.register();
                    break;

                case 2:
                    System.out.print("Nhap nhiet do: ");
                    int temp = sc.nextInt();
                    sensor.setTemperature(temp);
                    break;

                case 3:
                    System.out.println("Thoat!");
                    return;
            }
        }
    }
}