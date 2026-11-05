import java.util.Objects;

public class SpaceEquipment {
    protected String countryOfProducing;

    public SpaceEquipment(String countryOfProducing){
        this.countryOfProducing = countryOfProducing;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof SpaceEquipment)) return false;
        SpaceEquipment that = (SpaceEquipment) o;
        return Objects.equals(countryOfProducing, that.countryOfProducing);
    }

    @Override
    public int hashCode(){
        return Objects.hash(countryOfProducing);
    }

    @Override
    public String toString(){
        return "Страна производства космического оборудования: " + countryOfProducing;
    }

    public String getCountryOfProducing(){
        return countryOfProducing;
    }
}
