public enum Size{
    BIG("большая"), 
    SMALL("маленькая"), 
    MEDIUM("средняя");

    private final String label;

    Size(String label) {
        this.label = label;
    }

    public String getLabel() {
        return label;
    }

    @Override
    public String toString() {
        return label; 
    }
}