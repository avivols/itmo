package pokemons;
import ru.ifmo.se.pokemon.*;
import attacks.*;

public final class Delibird extends Pokemon{
    public Delibird(String name, int level){
        super(name, level);
        setType(Type.ICE, Type.FLYING);
        setMove(new IcyWind(), new Confide(), new BrutalSwing(), new Splash());
        setStats(45., 55., 45.,  65., 45., 75.);
        
    }
}
