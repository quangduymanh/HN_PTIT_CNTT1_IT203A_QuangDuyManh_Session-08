package Session08.Bai03.command;

import Session08.Bai03.device.Light;

public class LightOnCommand implements Command {
    private Light light;

    public LightOnCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOn();
    }

    public void undo() {
        light.turnOff();
        System.out.println("Undo: Den Bat (quay lai trang thai truoc)");
    }
}