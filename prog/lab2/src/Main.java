import ru.ifmo.se.pokemon.*;
import pokemons.*;

public class Main {
    public static void main(String[] args){
        Battle b = new Battle();
        Pokemon deli = new Delibird ("Максим Поташев", 1);
        Pokemon ekans = new Ekans("Александр Друзь", 1);
        Pokemon arbok = new Arbok("Федор Двинятин", 1);
        Pokemon tynamo = new Tynamo("Виктор Сиднев", 1);
        Pokemon eelektrik = new Eelektrik("Алесь Мухин", 1);
        Pokemon eelektross = new Eelektross("Оксана Петрунько", 1);
        b.addAlly(deli);
        b.addAlly(ekans);
        b.addAlly(arbok);
        b.addFoe(tynamo);
        b.addFoe(eelektross);
        b.addFoe(eelektrik);
        b.go();

    }
}