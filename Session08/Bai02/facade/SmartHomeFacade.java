package Session08.Bai02.facade;

import Session08.Bai02.adapter.*;

public class SmartHomeFacade {

    public void leaveHome() {
        System.out.println("FACADE: Tat den");
        System.out.println("FACADE: Tat quat");
        System.out.println("FACADE: Tat dieu hoa");
    }

    public void sleepMode() {
        System.out.println("FACADE: Tat den");
        System.out.println("FACADE: Dieu hoa set 28°C");
        System.out.println("FACADE: Quat chay toc do thap");
    }

    public void getCurrentTemperature() {
        TemperatureSensor sensor = new ThermometerAdapter(new OldThermometer());
        double temp = sensor.getTemperatureCelsius();

        System.out.printf("Nhiet do hien tai: %.1f°C (chuyen doi tu 78°F)\n", temp);
    }
}