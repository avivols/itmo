import java.util.Objects;

public class Clothes{
    private final String color;
    private final double weight;
    private final String type;

    public Clothes(String color, double weight, String type){
        this.color = color;
        this.weight = weight;
        this.type = type;
    }
    
    public void putOn(){
        System.out.println("Надет " + color + " " + type + " (вес: " + weight + ")");
    }
    public void takeOff(){
        System.out.println("Снят " + color + " " + type + " (вес: " + weight + ")");
    }
    public String getType() {return type;}
    public String getColor() {return color;}
    public double getWeight() {return weight;}

    @Override 
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Clothes)) return false;
        Clothes clothes = (Clothes) o;
        return weight == clothes.weight && Objects.equals(type, clothes.type) && Objects.equals(color, clothes.color);
    }

    @Override
    public int hashCode(){
        return Objects.hash(type, color, weight);
    }

    @Override
    public String toString() {
        return color + " " + type + " (вес: " + weight + ")";
    }
}