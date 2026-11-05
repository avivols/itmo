import java.util.Objects;

public class Rocket extends SpaceEquipment implements Movable{
    private final String color;
    private final boolean broken;
    
    public Rocket(String countryOfProducing, String color, boolean broken){
        super(countryOfProducing);
        this.color = color;
        this.broken = broken;
    }

    @Override
    public void move(){
        if (broken){
        System.out.println("Ракета сломана, она не может лететь");
    } else {
        System.out.println("Ракета взлетает в космос");
    }
    }

    public String getColor() {return color;}
    public boolean isBroken() {return broken;}

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Rocket)) return false;
        if (!super.equals(o)) {return false;}
        Rocket that = (Rocket) o;
        return broken == that.broken && Objects.equals(color, that.color);
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(), color, broken);
    }

    @Override
    public String toString(){
        if (broken){ return "Ракета, произвденная в "+ getCountryOfProducing() + " " + color + " цвета  сломана";}
        else{ return "Ракета, произвденная в "+ getCountryOfProducing() + " " + color + " цвета  не сломана";}
    }

}