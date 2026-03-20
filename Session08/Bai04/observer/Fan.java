package Session08.Bai04.observer;

public class Fan implements Observer {

    public void register() {
        System.out.println("Quat: Da dang ky nhan thong bao");
    }

    public void update(int temperature) {
        if (temperature < 20) {
            System.out.println("Quat: Nhiet do thap, tu dong TAT");
        } else if (temperature <= 25) {
            System.out.println("Quat: Nhiet do vua, chay toc do trung binh");
        } else {
            System.out.println("Quat: Nhiet do cao, chay toc do manh");
        }
    }
}