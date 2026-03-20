package Session08.Bai05.command;

public class SleepModeCommand implements Command {
    private Command[] commands;

    public SleepModeCommand(Command[] commands) {
        this.commands = commands;
    }

    public void execute() {
        for (Command cmd : commands) {
            cmd.execute();
        }
    }
}