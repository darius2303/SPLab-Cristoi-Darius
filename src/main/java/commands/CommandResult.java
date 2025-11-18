package commands;

public class CommandResult<T> {
    private final boolean success;
    private final T payload;
    private final String message;
    private CommandResult(boolean success, T payload, String message) {
        this.success = success; this.payload = payload; this.message = message;
    }
    public static <T> CommandResult<T> ok(T payload) { return new CommandResult<>(true, payload, null); }
    public static <T> CommandResult<T> fail(String message) { return new CommandResult<>(false, null, message); }
    public boolean isSuccess() { return success; }
    public T getPayload() { return payload; }
    public String getMessage() { return message; }
}
