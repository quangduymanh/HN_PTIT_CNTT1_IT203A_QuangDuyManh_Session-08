package Session08.Bai05;

import Session08.Bai05.command.*;
import Session08.Bai05.device.*;
import Session08.Bai05.observer.*;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Device
        Light light = new Light();
        Fan fan = new Fan();
        AirConditioner ac = new AirConditioner();

        // Sensor
        TemperatureSensor sensor = new TemperatureSensor();
        sensor.attach(fan);
        sensor.attach(ac);

        // Command
        Command sleepMode = new SleepModeCommand(new Command[]{
                new LightOffCommand(light),
                new ACSetTempCommand(ac),
                new FanLowCommand(fan)
        });

        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Kich hoat che do ngu");
            System.out.println("2. Thay doi nhiet do");
            System.out.println("3. Thoat");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    sleepMode.execute();
                    break;

                case 2:
                    System.out.print("Nhap nhiet do: ");
                    int t = sc.nextInt();
                    sensor.setTemperature(t);
                    break;

                case 3:
                    return;
            }
        }
    }
}