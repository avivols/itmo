import java.util.Objects;

public class EducatedPeople extends Human{

    protected boolean glassesOn;
    protected Education levelOfEducation;
    protected static final String EDUCATEDPERSON = "Образованный человек";

    public EducatedPeople(String name, double healthPoints, SpaceSuit spaceSuit, Sex sex, Planet location, Position position, boolean glassesOn, Education levelOfEducation){
        super(name, healthPoints, spaceSuit, sex, location, position);
        this.levelOfEducation = levelOfEducation;
        this.glassesOn = glassesOn;
    }

    @Override
    public String say(){
        return "Я это знаю.";
    }

    public Education getLevelOfEducation(){return levelOfEducation;}
    public boolean isGlassesOn(){return glassesOn;}

    public void putGlassesON(){
        this.glassesOn = true;
    }

    public void takeGlassesOff(){
        this.glassesOn = false;
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof EducatedPeople)) return false;
        if (!super.equals(o)) return false;
        EducatedPeople that = (EducatedPeople) o;
        return glassesOn == that.glassesOn && levelOfEducation == that.levelOfEducation;
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(), levelOfEducation, glassesOn);
    }

    @Override
    public String toString(){
        return "Образованный человек " + name + "(пол: " + sex+ ", здоровье: "+ healthPoints+", образование: "+levelOfEducation+") находится в" + position;
    }
}