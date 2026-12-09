public enum Sex{
    MALE("мужской"), 
    FEMALE("женский");

    private final String label;

    Sex(String label) {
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
