package Session08.Bai05.command;

import Session08.Bai05.device.Fan;

public class FanLowCommand implements Command {
    private Fan fan;

    public FanLowCommand(Fan fan) {
        this.fan = fan;
    }

    public void execute() {
        System.out.println("SleepMode: Quat toc do thap");
        fan.setSpeed("thap");
    }
}