package Session08.Bai05.command;

import Session08.Bai05.device.AirConditioner;

public class ACSetTempCommand implements Command {
    private AirConditioner ac;

    public ACSetTempCommand(AirConditioner ac) {
        this.ac = ac;
    }

    public void execute() {
        System.out.println("SleepMode: Dieu hoa set 28°C");
        ac.setTemperature(28);
    }
}