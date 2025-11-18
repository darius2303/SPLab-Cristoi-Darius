package model;

public class TaskStatus {
    public enum Status { PENDING, RUNNING, SUCCESS, FAILED }
    private final String taskId;
    private Status status;
    private String message;
    public TaskStatus(String taskId) { this.taskId = taskId; this.status = Status.PENDING; }
    public String getTaskId() { return taskId; }
    public Status getStatus() { return status; }
    public void setStatus(Status status) { this.status = status; }
    public String getMessage() { return message; }
    public void setMessage(String message) { this.message = message; }
}
