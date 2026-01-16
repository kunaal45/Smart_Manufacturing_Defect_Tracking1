package model;

public class Operator {
    private int operatorId;
    private String operatorName;
    private String shift;
    private int experience;

    public Operator(int operatorId, String operatorName, String shift, int experience) {
        this.operatorId = operatorId;
        this.operatorName = operatorName;
        this.shift = shift;
        this.experience = experience;
    }

    public int getOperatorId() {
        return operatorId;
    }
    public String getOperatorName() {
        return operatorName;
    }
    public String getShift() {
        return shift;
    }
    public int getExperience() {
        return experience;
    }

    @Override
    public String toString() {
        return String.format("Operator[ID=%d, NAME=%s ,Shift=%s, Exp=%d yrs]",
                operatorId, operatorName, shift, experience);
    }
}