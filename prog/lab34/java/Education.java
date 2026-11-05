public enum Education{
    SCHOOL("школьное"), 
    UNIVERSITY("высшее"), 
    COLLEGE("среднее специальное"), 
    ACADEMY("академическое");

    private final String label;

    Education(String label) {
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