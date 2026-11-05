public enum TypeOfPlanet{
    PLANET("планета"),
    STAR("звезда"),
    DWARF_PLANET("карликовая планета"),
    MOON("Луна"),
    NATURAL_SATELLITE("естественный спутник");

    private final String label;

    TypeOfPlanet(String label) {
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
