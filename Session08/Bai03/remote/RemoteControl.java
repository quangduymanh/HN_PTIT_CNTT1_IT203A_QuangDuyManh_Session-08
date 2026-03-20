package Session08.Bai03.remote;

import Session08.Bai03.command.Command;
import java.util.Stack;

public class RemoteControl {
    private Command[] slots = new Command[10];
    private Stack<Command> history = new Stack<>();

    public void setCommand(int slot, Command command) {
        slots[slot] = command;
        System.out.println("Da gan " + command.getClass().getSimpleName() + " cho nut " + slot);
    }

    public void pressButton(int slot) {
        if (slots[slot] != null) {
            slots[slot].execute();
            history.push(slots[slot]);
        } else {
            System.out.println("Nut chua duoc gan!");
        }
    }

    public void undo() {
        if (!history.isEmpty()) {
            Command cmd = history.pop();
            cmd.undo();
        } else {
            System.out.println("Khong co gi de undo!");
        }
    }
}