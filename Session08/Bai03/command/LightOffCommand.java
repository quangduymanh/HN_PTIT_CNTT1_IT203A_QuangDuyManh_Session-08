package Session08.Bai03.command;

import Session08.Bai03.device.Light;

public class LightOffCommand implements Command {
    private Light light;

    public LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOff();
    }

    public void undo() {
        light.turnOn();
        System.out.println("Undo: Den Bat (quay lai trang thai truoc)");
    }
}