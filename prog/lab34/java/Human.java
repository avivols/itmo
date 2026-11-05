import java.util.Objects;

public abstract class Human implements Movable{
    protected String name;
    protected double healthPoints;
    protected SpaceSuit spaceSuit;
    protected Sex sex;
    protected Planet location;
    protected Position position;

    public Human(String name, double healthPoints, SpaceSuit spaceSuit, Sex sex, Planet location, Position position){
        this.name = name;
        this.healthPoints = healthPoints;
        this.spaceSuit = spaceSuit;
        this.sex = sex;
        this.location = location; 
        this.position = position;
    }

    public void putOn(SpaceSuit suit){
        if (suit == null){
            throw new IllegalArgumentException("Скафандр не может быть null");
        }
        suit.putOn();
        this.spaceSuit = suit;
    }

    public void takeOff(){
        if (this.spaceSuit != null){
            this.spaceSuit.takeOff();
            this.spaceSuit = null;
        } else {
            System.out.println(name + " не в скафадре");
        }
    }

    public abstract String say();

    @Override
    public void move(){
        if (healthPoints > 0){System.out.println("Человек двигается");}
        else {System.out.println("Человек не может двигаться, он мертв");}
    }

    public String getName() {return name;}
    public Sex getSex() {return sex;}
    public double getHeatlPoints() {return healthPoints;}
    public boolean isSpaceSuitOn() { return spaceSuit!=null;}
    public Planet getLocation() {return location;}
    public Position getPosition(){return position;}
    public boolean isOnSurface(){return position == Position.SURFACE;}
    public boolean isInRocket(){return position == Position.ROCKET;}
    public boolean isInCave(){return position == Position.CAVE;}

    @Override
    public boolean equals(Object o){
        if (this ==o ) return true;
        if (!(o instanceof Human)) return false;
        Human human = (Human) o;
        return Double.compare(healthPoints, human.healthPoints) == 0 && Objects.equals(name, human.name) && Objects.equals(spaceSuit, human.spaceSuit) && sex == human.sex && Objects.equals(location, human.location) && Objects.equals(position, human.position); 
    }
    
    @Override
    public int hashCode(){
        return Objects.hash(name, healthPoints, spaceSuit, sex, location, position);
    }

    @Override
    public String toString(){
        return "Человек " + name + "(пол: " + sex+ ", здоровье: "+ healthPoints+") находится в "+ position;}
}