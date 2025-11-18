package commands.executors;

import commands.Command;
import commands.CommandResult;
import model.TaskStatus;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.*;

public class AsyncCommandExecutor implements CommandExecutor {
    private final ExecutorService executor = Executors.newFixedThreadPool(4);
    private final Map<String, Future<CommandResult<?>>> tasks = new ConcurrentHashMap<>();
    private final Map<String, TaskStatus> statuses = new ConcurrentHashMap<>();

    public String submit(Command<?> command) {
        String taskId = UUID.randomUUID().toString();
        TaskStatus ts = new TaskStatus(taskId);
        ts.setStatus(TaskStatus.Status.PENDING);
        statuses.put(taskId, ts);
        Future<CommandResult<?>> future = executor.submit(() -> {
            ts.setStatus(TaskStatus.Status.RUNNING);
            try {
                CommandResult<?> res = command.execute();
                if (res.isSuccess()) ts.setStatus(TaskStatus.Status.SUCCESS);
                else { ts.setStatus(TaskStatus.Status.FAILED); ts.setMessage(res.getMessage()); }
                return res;
            } catch (Throwable t) {
                ts.setStatus(TaskStatus.Status.FAILED);
                ts.setMessage(t.getMessage());
                throw t;
            }
        });
        tasks.put(taskId, future);
        return taskId;
    }

    public TaskStatus getStatus(String taskId) {
        return statuses.get(taskId);
    }

    public CommandResult<?> getResultIfDone(String taskId) {
        Future<CommandResult<?>> f = tasks.get(taskId);
        if (f == null) return null;
        if (f.isDone()) {
            try {
                return f.get();
            } catch (Exception e) {
                return CommandResult.fail(e.getMessage());
            }
        }
        return null;
    }

    @Override
    public <T> CommandResult<T> execute(Command<T> command) {
        try {
            Future<CommandResult<T>> future = executor.submit(command::execute);
            return future.get();
        } catch (Exception e) {
            return CommandResult.fail(e.getMessage());
        }
    }

    public void shutdown() {
        executor.shutdown();
    }
}
