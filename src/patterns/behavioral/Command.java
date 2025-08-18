package patterns.behavioral;

@FunctionalInterface
public interface Command {
    void execute() throws Exception;
}
