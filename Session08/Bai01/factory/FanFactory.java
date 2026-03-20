package Session08.Bai01.factory;

import Session08.Bai01.entity.Device;
import Session08.Bai01.entity.Fan;

public class FanFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("FanFactory: Da tao quat moi.");
        return new Fan();
    }
}