package commands.executors;

import commands.Command;
import commands.CommandResult;

public interface CommandExecutor {
    <T> CommandResult<T> execute(Command<T> command);
}
