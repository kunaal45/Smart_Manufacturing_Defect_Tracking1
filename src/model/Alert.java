package model;

public class Alert {

    private int alertId;
    private int machineId;
    private String alertType;
    private String severity;
    private String message;

    public Alert(int machineId, String alertType, String severity, String message) {
        this.machineId = machineId;
        this.alertType = alertType;
        this.severity = severity;
        this.message = message;
    }

    public int getMachineId() { return machineId; }
    public String getAlertType() { return alertType; }
    public String getSeverity() { return severity; }
    public String getMessage() { return message; }

    @Override
    public String toString() {
        return String.format("[%s] %s - Machine %d: %s",
                severity, alertType, machineId, message);
    }
}
