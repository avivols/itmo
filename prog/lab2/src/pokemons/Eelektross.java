package pokemons;
import ru.ifmo.se.pokemon.*;
import attacks.*;

public final class Eelektross extends Tynamo{
    public Eelektross(String name, int level){
        super(name, level);
        addMove(new Crunch());
        setStats(85.,115., 80., 105., 80., 50.);
        
    }
}
