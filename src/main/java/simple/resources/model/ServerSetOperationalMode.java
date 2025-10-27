package simple.resources.model;

public class ServerSetOperationalMode {
    private String serverSetName;
    private  OperationalMode operationalMode;

    public ServerSetOperationalMode( String serverSetName, OperationalMode operationalMode) {
        this.operationalMode = operationalMode;
        this.serverSetName = serverSetName;
    }

    public ServerSetOperationalMode() {
    }

    public OperationalMode getOperationalMode() {
        return operationalMode;
    }

    public void setOperationalMode(OperationalMode operationalMode) {
        this.operationalMode = operationalMode;
    }

    public void setServerSetName(String serverSetName) {
        this.serverSetName = serverSetName;
    }

    public String getServerSetName() {
        return serverSetName;
    }
}
