import java.util.Objects;

public class Doctor extends EducatedPeople{
    protected String typeOfDoctor;
    protected static final String DOCTOR = "Доктор";

    public Doctor(String name, double healthPoints, SpaceSuit spaceSuit, Sex sex, Planet location, Position position, boolean glassesOn, Education levelOfEducation, String typeOfDoctor){
        super(name, healthPoints, spaceSuit, sex, location, position, glassesOn, levelOfEducation);
        this.typeOfDoctor = typeOfDoctor;
    }

    public void diagnose(Human patient){
        System.out.println( DOCTOR + " " +getName() + " (" + typeOfDoctor + ") сказал, что " + patient.getName() + " плохо себя чувствует, поэтому его нужно немедленно отправить в ракету, где он сможет освободиться от тяжелого скафандра.");
    }

    public String getTypeOfDcotor(){return typeOfDoctor;}

    @Override
    public String say(){
        return "Я "+DOCTOR +"-"+typeOfDoctor+", "+super.say();
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Doctor)) return false;
        if (!super.equals(o)) return false;
        Doctor that = (Doctor) o;
        return Objects.equals(typeOfDoctor, that.typeOfDoctor);
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(), typeOfDoctor);
    }
    
     @Override
    public String toString(){
        return DOCTOR+"-"+typeOfDoctor + " " + name + "(пол: " + sex+ ", здоровье: "+ healthPoints+", образование: "+levelOfEducation+") находится в" + location;
    
    }

}