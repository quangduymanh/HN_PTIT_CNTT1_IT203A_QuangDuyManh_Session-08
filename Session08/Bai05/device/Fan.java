package Session08.Bai05.device;

import Session08.Bai05.observer.Observer;

public class Fan implements Observer {
    private String speed = "tat";

    public void setSpeed(String speed) {
        this.speed = speed;
        System.out.println("Quat: Chay toc do " + speed);
    }

    public void update(int temp) {
        if (temp > 30) {
            System.out.println("Quat: Nhiet do cao, chay toc do manh");
        }
    }
}