package model;

public class SoftwareDefect extends Defect{

    public SoftwareDefect(int machineId, int operatorId, String severity) {
        super(machineId, operatorId, severity);
    }

    @Override
    public String getDefectType() {
        return "SOFTWARE";
    }

    @Override
    public String getRecommendedAction() {
        if ("HIGH".equals(severity)) {
            return "URGENT: Update firmware, backup data, restart control system";
        } else if ("MEDIUM".equals(severity)) {
            return "Clear error logs and run diagnostics";
        } else {
            return "Schedule software update in next maintenance window";
        }
    }

    @Override
    public double getEstimatedRepairCost() {
        return "HIGH".equals(severity) ? 12000 : "MEDIUM".equals(severity) ? 6000 : 2000;
    }
}
