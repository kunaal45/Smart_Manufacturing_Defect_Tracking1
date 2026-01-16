package model;

public class Machine {
    private int machineId;
    private String machineName;
    private String machineType;
    private String status;

    public Machine(int machineId,String machineName,String machineType) {
        this.machineId = machineId;
        this.machineName = machineName;
        this.machineType = machineType;
        this.status = "ACTIVE";
    }

    public int getMachineId() {
        return machineId;
    }
    public String getMachineName(){
        return machineName;
    }
    public String getMachineType(){
        return machineType;
    }
    public String getStatus(){
        return status;
    }
    public void setStatus(String status){
        this.status = status;
    }

    @Override
    public String toString() {
        return String.format("Machine[ID=%d, Name=%s, Type=%s, Status=%s]",
                machineId, machineName, machineType, status);
    }
}
