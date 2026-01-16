package model;

public class MechanicalDefect extends Defect {

    public MechanicalDefect(int machineId, int operatorId, String severity) {
        super(machineId, operatorId, severity);
    }

    @Override
    public String getDefectType() {
        return "MECHANICAL";
    }

    @Override
    public String getRecommendedAction() {
        if ("HIGH".equals(severity)) {
            return "URGENT: Replace worn parts, check gears and bearings";
        } else if ("MEDIUM".equals(severity)) {
            return "Lubricate moving parts and inspect wear patterns";
        } else {
            return "Routine maintenance required";
        }
    }

    @Override
    public double getEstimatedRepairCost() {
        return "HIGH".equals(severity) ? 20000 : "MEDIUM".equals(severity) ? 10000 : 4000;
    }

}
