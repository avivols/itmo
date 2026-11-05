package pokemons;
import ru.ifmo.se.pokemon.*;
import attacks.*;

public final class Arbok extends Ekans{
    public Arbok(String name, int level){
        super(name, level);
        addMove(new Crunch());
        setStats(60., 95., 69., 65., 79., 80.);
    }
}
