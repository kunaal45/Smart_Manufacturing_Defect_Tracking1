package model;
 import java.util.*;

public abstract class Defect {
    protected int defectId;
    protected int operatorId;
    protected int machineId;
    protected String severity;
    protected String description;
    protected String status;

    public Defect(int machineId, int operatorId, String severity) {
        this.machineId = machineId;
        this.operatorId = operatorId;
        this.severity = severity;
        this.status = "OPEN";
    }

    public abstract String getDefectType();

    public abstract String getRecommendedAction();

    public abstract double getEstimatedRepairCost();

    public String getDefectInfo() {
        return String.format("Defect[Type=%s, Machine=%d, Severity=%s]",
                getDefectType(), machineId, severity);
    }

    public int getDefectId() {
        return defectId;
    }

    public void setDefectId(int id) {
        this.defectId = id;
    }

    public int getMachineId() {
        return machineId;
    }

    public int getOperatorId() {
        return operatorId;
    }

    public String getSeverity() {
        return severity;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}


