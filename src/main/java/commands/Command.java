package commands;

public interface Command<T> {
    CommandResult<T> execute();
}
