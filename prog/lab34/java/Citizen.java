//import java.util.Objects;

public class Citizen extends Human{

    protected static final String CITIZEN = "Гражданин";

    public Citizen(String name, double healthPoints, SpaceSuit spaceSuit, Sex sex, Planet location, Position position){
        super(name, healthPoints, spaceSuit, sex, location, position);
    }

    @Override
    public String say(){
        return "Я "+ CITIZEN +getName();
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Citizen)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode(){
        return super.hashCode();
    }

    @Override
    public String toString(){
        return CITIZEN+" " + name + "(пол: " + sex+ ", здоровье: "+ healthPoints+") находится в" + position;

    }

}