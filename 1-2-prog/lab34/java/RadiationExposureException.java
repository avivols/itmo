import java.util.Objects;

public class RadiationExposureException extends Exception{
    private final String message;
    private final Human victim;
    private final SpaceRay radiationSource;

    public RadiationExposureException(Human victim, SpaceRay radiationSource){
        this.victim = victim;
        this.radiationSource = radiationSource;
        this.message = "Жертва: " + victim.getName() + " получил урон от космического луча ("+String.format("%.2f", radiationSource.damageHuman())+" HP)";
    }

    @Override
    public String getMessage(){return message;}

    public Human getVictim(){return victim;}

    public SpaceRay getRadiationSource(){ return radiationSource;}

    @Override
    public String toString(){
        return "Исключение облучения: " + "пострадавший - " + victim.getName() + ", источник - " + radiationSource + ", сообщение: '" + getMessage()+"'";
    }

    @Override
    public boolean equals(Object o){
        if (this==o) return true;
        if (!(o instanceof RadiationExposureException)) return false;
        RadiationExposureException that = (RadiationExposureException) o;
        return Objects.equals(message, that.message) && Objects.equals(victim, that.victim) && Objects.equals(radiationSource, that.radiationSource);
    }

    @Override
    public int hashCode(){
        return Objects.hash(message, victim, radiationSource);
    }
}
