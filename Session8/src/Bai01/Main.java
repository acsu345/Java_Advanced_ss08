package Bai01;

import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static List<Device> devices = new ArrayList<>();

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== SMART HOME SYSTEM =====");
            System.out.println("1. Kết nối phần cứng");
            System.out.println("2. Tạo thiết bị mới");
            System.out.println("3. Bật thiết bị");
            System.out.println("4. Tắt thiết bị");
            System.out.println("0. Thoát");

            System.out.print("Chọn: ");
            choice = sc.nextInt();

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

                case 0:
                    System.out.println("Thoát chương trình.");
                    break;

                default:
                    System.out.println("Lựa chọn không hợp lệ.");
            }

        } while (choice != 0);
    }

    static void createDevice() {
        System.out.println("Chọn loại thiết bị:");
        System.out.println("1. Đèn");
        System.out.println("2. Quạt");
        System.out.println("3. Điều hòa");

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
                System.out.println("Loại không hợp lệ.");
                return;
        }

        Device device = factory.createDevice();
        devices.add(device);
    }

    static void turnOnDevice() {
        if (devices.isEmpty()) {
            System.out.println("Chưa có thiết bị.");
            return;
        }

        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". Device " + (i + 1));
        }

        System.out.print("Chọn thiết bị: ");
        int index = sc.nextInt() - 1;

        devices.get(index).turnOn();
    }

    static void turnOffDevice() {
        if (devices.isEmpty()) {
            System.out.println("Chưa có thiết bị.");
            return;
        }

        for (int i = 0; i < devices.size(); i++) {
            System.out.println((i + 1) + ". Device " + (i + 1));
        }

        System.out.print("Chọn thiết bị: ");
        int index = sc.nextInt() - 1;

        devices.get(index).turnOff();
    }
}
