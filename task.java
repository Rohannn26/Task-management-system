public class task {
    private String taskId;
    private String description;
    private team_member assignedTo; // Reference to the assigned team member
    private boolean isCompleted;

    public task(String taskId, String description) {
        this.taskId = taskId;
        this.description = description;
        this.isCompleted = false; // Task is not completed by default
    }

    public String getTaskId() {
        return taskId;
    }

    public String getDescription() {
        return description;
    }

    public team_member getAssignedTo() {
        return assignedTo;
    }

    public void assignTo(team_member member) {
        this.assignedTo = member;
    }

    public boolean isCompleted() {
        return isCompleted;
    }

    public void markAsCompleted() {
        this.isCompleted = true;
    }

    @Override
    public String toString() {
        String assigneeInfo = (assignedTo != null) ? assignedTo.getName() : "Unassigned";
        return "Task [ID: " + taskId + ", Description: '" + description + "', Assigned To: " + assigneeInfo + ", Completed: " + isCompleted + "]";
    }
}