public class SpaceRay {
    private double damageHP;
    final double MINDAMAGE = 1.0;
    final double MAXDAMAGE =10.0;

    public SpaceRay(){
        this.damageHP = MINDAMAGE + Math.random()*(MAXDAMAGE - MINDAMAGE);
    }

    public double damageHuman(){
        return damageHP;
    }
    
    @Override
    public String toString(){
        return "Космический луч (урон: " + damageHP + ")";
    }
}

