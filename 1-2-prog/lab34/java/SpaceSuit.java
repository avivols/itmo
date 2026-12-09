import java.util.ArrayList;
import java.util.List; 
import java.util.Objects;

public class SpaceSuit extends SpaceEquipment {
    private final double weight;
    private final List<Clothes> parts;

    public SpaceSuit(String countryOfProducing, List<Clothes> parts){
        super(countryOfProducing);
        this.parts = new ArrayList<>(parts);

        double total = 0.0;
        for (Clothes part : this.parts){
            total += part.getWeight();
        }
        this.weight = total;
    }

    public void putOn(){
        System.out.println("Надевание скафанда (вес: " + weight + "):");
        for (Clothes part : parts){
            part.putOn();
        }
    }

    public void takeOff(){
        System.out.println("Снятие скафандра (вес: " + weight + "):");
        for (Clothes part : parts){
            part.takeOff();
        }
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof SpaceSuit)) return false;
        if (!super.equals(o)) return false;
        SpaceSuit that = (SpaceSuit) o;
        return weight == that.weight && Objects.equals(this.parts, that.parts);
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(), weight, parts);
    }

    @Override
    public String toString(){
        return "Скафандр (Вес: " + weight +". Страна производства: " + getCountryOfProducing() + ")";
    }

}