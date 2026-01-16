package model;

public class ElectricalDefect extends Defect {

    public ElectricalDefect(int machineId, int operatorId, String severity) {
        super(machineId,operatorId,severity);
    }

    @Override
    public String getDefectType() {
        return "ELECTRICAL DEFECT";
    }

    @Override
    public String getRecommendedAction() {
        if("HIGH".equals(severity)) {
            return "URGENT: Shutdown machine, check wiring and circuit breakers immediately";
        }
        else if("MEDIUM".equals(severity)) {
            return "Schedule electrical inspection within 24 hours";
        }
        else {
            return "Monitor electrical systems during next maintenance";
        }
    }
    @Override
    public double getEstimatedRepairCost() {
        return "HIGH".equals(severity) ?  15000 : "MEDIUM".equals(severity) ? 8000 : 3000;
    }
}
