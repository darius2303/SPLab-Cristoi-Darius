package commands.executors;

import commands.Command;
import commands.CommandResult;


public class SyncCommandExecutor implements CommandExecutor {
    @Override
    public <T> CommandResult<T> execute(Command<T> command) {
        return command.execute();
    }
}
