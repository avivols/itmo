import java.util.Objects;

public class Engineer extends EducatedPeople{
    protected String specialization;
    protected boolean agreesWithDoctor;
    protected static final String ENGINEER = "Инженер";

    public Engineer(String name, double healthPoints, SpaceSuit spaceSuit, Sex sex, Planet location, Position position, boolean glassesOn, Education levelOfEducation, boolean agreesWithDoctor, String specialization){
        super(name, healthPoints, spaceSuit, sex, location, position, glassesOn, levelOfEducation);
        this.agreesWithDoctor = agreesWithDoctor;
        this.specialization = specialization; 
    }

    public String getSpecialization(){return specialization;}
    public boolean reachedAgreementWithDoctor(){return agreesWithDoctor;}

    public void giveOrder(String order){
        System.out.println("\n"+getName() + " отдал распоряжение " + order + ".");
    }

    @Override
    public String say(){
        return "Я - инженер." + ", "+super.say();
    }

    @Override
    public boolean equals(Object o){
        if (this == o) return true;
        if (!(o instanceof Engineer)) return false;
        if (!super.equals(o)) return false;
        Engineer that = (Engineer) o;
        return agreesWithDoctor == that.agreesWithDoctor && Objects.equals(specialization, that.specialization);
    }

    @Override
    public int hashCode(){
        return Objects.hash(super.hashCode(), specialization, agreesWithDoctor);
    }
    
    @Override
    public String toString(){
        return ENGINEER+"-"+specialization +" " + name + "(пол: " + sex+ ", здоровье: "+ healthPoints+", образование: "+levelOfEducation+") находится в" + position;
    }
}