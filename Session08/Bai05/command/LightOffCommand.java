package Session08.Bai05.command;

import Session08.Bai05.device.Light;

public class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        System.out.println("SleepMode: Tat den");
        light.turnOff();
    }
}