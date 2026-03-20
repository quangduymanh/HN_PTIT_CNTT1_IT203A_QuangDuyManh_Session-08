package Session08.Bai05.device;

import Session08.Bai05.observer.Observer;

public class AirConditioner implements Observer {
    private int temperature = 25;

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Dieu hoa: Nhiet do = " + temp);
    }

    public void update(int temp) {
        if (temp > 30) {
            System.out.println("Dieu hoa: Nhiet do = " + temperature + " (van giu)");
        }
    }
}