package Session08.Bai01.factory;

import Session08.Bai01.entity.Device;
import Session08.Bai01.entity.AirConditioner;

public class AirConditionerFactory extends DeviceFactory {
    public Device createDevice() {
        System.out.println("AirConditionerFactory: Da tao dieu hoa moi.");
        return new AirConditioner();
    }
}