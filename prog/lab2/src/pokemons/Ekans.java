package pokemons;
import ru.ifmo.se.pokemon.*;
import attacks.*;

public class Ekans extends Pokemon{
    public Ekans(String name, int level){
        super(name, level);
        setType(Type.POISON);
        setMove(new PoisonSting(), new Rest(), new SludgeBomb());
        setStats(35., 60., 44.,  40., 54., 55.);
        
    }
}

