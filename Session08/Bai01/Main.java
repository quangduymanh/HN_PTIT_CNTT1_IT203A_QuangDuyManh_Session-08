package Session08.Bai01;

import Session08.Bai01.entity.*;
import Session08.Bai01.factory.*;

import java.util.*;

public class Main {
    static Scanner sc = new Scanner(System.in);
    static List<Device> devices = new ArrayList<>();
    public static void main(String[] args) {
        while (true) {
            System.out.println("\n===== MENU =====");
            System.out.println("1. Ket noi phan cung");
            System.out.println("2. Tao thiet bi");
            System.out.println("3. Bat thiet bi");
            System.out.println("4. Tat thiet bi");
            System.out.println("5. Thoat");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    HardwareConnection.getInstance();
                    break;

                case 2:
                    createDevice();
                    break;

                case 3:
                    turnOnDevice();
                    break;

                case 4:
                    turnOffDevice();
                    break;

                case 5:
                    System.out.println("Thoat chuong trinh.");
                    return;

                default:
                    System.out.println("Lua chon khong hop le!");
            }
        }
    }

    static void createDevice() {
        System.out.println("Chon loai:");
        System.out.println("1. Den");
        System.out.println("2. Quat");
        System.out.println("3. Dieu hoa");

        int type = sc.nextInt();
        DeviceFactory factory = null;

        switch (type) {
            case 1:
                factory = new LightFactory();
                break;
            case 2:
                factory = new FanFactory();
                break;
            case 3:
                factory = new AirConditionerFactory();
                break;
            default:
                System.out.println("Loai khong hop le!");
                return;
        }

        Device device = factory.createDevice();
        devices.add(device);
    }

    static void turnOnDevice() {
        if (devices.isEmpty()) {
            System.out.println("Chua co thiet bi!");
            return;
        }

        showDevices();
        int index = sc.nextInt() - 1;

        if (index >= 0 && index < devices.size()) {
            devices.get(index).turnOn();
        } else {
            System.out.println("Khong hop le!");
        }
    }

    static void turnOffDevice() {
        if (devices.isEmpty()) {
            System.out.println("Chua co thiet bi!");
            return;
        }

        showDevices();
        int index = sc.nextInt() - 1;

        if (index >= 0 && index < devices.size()) {
            devices.get(index).turnOff();
        } else {
            System.out.println("Khong hop le!");
        }
    }

    static void showDevices() {
        System.out.println("Danh sach thiet bi:");
        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". Thiet bi " + (i + 1));
        }
    }
}