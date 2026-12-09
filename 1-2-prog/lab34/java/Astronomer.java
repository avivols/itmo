//import java.util.Objects;

public class Astronomer extends EducatedPeople{

    protected static final String ASTRONOMER = "Астроном";

    public Astronomer(String name, double healthPoints, SpaceSuit spaceSuit, Sex sex, Planet location, Position position, boolean glassesOn, Education levelOfEducation){
         super(name, healthPoints, spaceSuit, sex, location, position, glassesOn, levelOfEducation);
    }

    public void leadCitizens(){
        System.out.println(ASTRONOMER +getName()+" сопровождает группу граждан");
    }

    @Override
    public String say(){
        return "Я "+ASTRONOMER+", "+super.say();
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Astronomer)) return false;
        return super.equals(o);
    }

    @Override
    public int hashCode(){
        return super.hashCode();
    }
    
    @Override
    public String toString(){return ASTRONOMER + " " + name + "(пол: " + sex+ ", здоровье: "+ healthPoints+", образование: "+levelOfEducation+") находится в" + position;}

}