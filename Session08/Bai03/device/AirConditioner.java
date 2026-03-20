package Session08.Bai03.device;

public class AirConditioner {
    private int temperature = 25;

    public void setTemperature(int temp) {
        this.temperature = temp;
        System.out.println("Dieu hoa: Nhiet do = " + temp);
    }

    public int getTemperature() {
        return temperature;
    }
}