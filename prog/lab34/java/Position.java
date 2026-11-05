public enum Position{
    CAVE("пещера"),
    SURFACE("поверхность"),
    ROCKET("ракета");

    private final String label;

    Position(String label){
        this.label = label;
    }

    public String getLabel(){
        return label;
    }

    @Override
    public String toString(){
        return label;
    }
}