package Bai02;

class Light {
    void turnOff() {
        System.out.println("FACADE: Tắt đèn");
    }
}
class Fan {
    void turnOff() {
        System.out.println("FACADE: Tắt quạt");
    }

    void setLowSpeed() {
        System.out.println("FACADE: Quạt chạy tốc độ thấp");
    }
}
class AirConditioner {
    void turnOff() {
        System.out.println("FACADE: Tắt điều hòa");
    }

    void setTemperature(int temp) {
        System.out.println("FACADE: Điều hòa set " + temp + "°C");
    }
}
