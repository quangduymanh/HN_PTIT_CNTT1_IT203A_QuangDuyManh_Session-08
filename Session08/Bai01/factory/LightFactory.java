package Session08.Bai01.factory;

import Session08.Bai01.entity.Device;
import Session08.Bai01.entity.Light;

public class LightFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("LightFactory: Da tao den moi.");
        return new Light();
    }
}