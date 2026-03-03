package supremacy.dungeon.protocol;

public class Request {
    private String command;
    private String args; // optional arguments

    public Request() {
    } // for JSON deserialization

    public Request(String command, String args) {
        this.command = command;
        this.args = args;
    }

    public String getCommand() {
        return command;
    }

    public void setCommand(String command) {
        this.command = command;
    }

    public String getArgs() {
        return args;
    }

    public void setArgs(String args) {
        this.args = args;
    }
}