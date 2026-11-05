package pokemons;
import ru.ifmo.se.pokemon.*;
import attacks.*;

public class Eelektrik extends Tynamo{
    public Eelektrik(String name, int level){
        super(name, level);
        addMove(new AcidSpray());
        setStats(65., 85., 70., 75., 70., 40.);
    }
}
