package simple.resources.model;

public class ResourceOperationMode {
   private String regExPattern;
    private OperationalMode operationalMode;

    public ResourceOperationMode(String regExPattern, OperationalMode operationalMode) {
        this.regExPattern = regExPattern;
        this.operationalMode = operationalMode;
    }

    public ResourceOperationMode() {
    }

    public String getRegExPattern() {
        return regExPattern;
    }

    public void setRegExPattern(String regExPattern) {
        this.regExPattern = regExPattern;
    }

    public OperationalMode getOperationalMode() {
        return operationalMode;
    }

    public void setOperationalMode(OperationalMode operationalMode) {
        this.operationalMode = operationalMode;
    }
}
