import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        try {
            Planet moon = new Planet(Size.SMALL, TypeOfPlanet.MOON, false);

            List<Clothes> suitParts = new ArrayList<>();
            suitParts.add(new Clothes("белый", 0.5, "перчатки"));
            suitParts.add(new Clothes("белый", 1.5, "шлем"));
            suitParts.add(new Clothes("белый", 3.0, "комбинезон"));
            suitParts.add(new Clothes("белый", 1.0, "ботинки"));

            SpaceSuit neznaikaSuit = new SpaceSuit("СССР", suitParts);

            Citizen neznaika = new Citizen("Незнайка", 10.0, neznaikaSuit, Sex.MALE, moon, Position.CAVE);
            Doctor pill = new Doctor("Пилюлькин", 10.0, null, Sex.MALE, moon, Position.CAVE, true, Education.UNIVERSITY, "терапевт");
            Astronomer zvezdochkin = new Astronomer("Звёздочкин", 10.0, null, Sex.MALE, moon, Position.CAVE, true, Education.ACADEMY);
            Engineer znaika = new Engineer("Знайка", 10.0, null, Sex.MALE, moon, Position.CAVE, true, Education.UNIVERSITY, false, "ракетостроение");
            Citizen fuxia = new Citizen("Фуксия", 10.0, null, Sex.FEMALE, moon, Position.CAVE);
            Citizen seledochka = new Citizen("Селедочка", 10.0, null, Sex.FEMALE, moon, Position.CAVE);

            boolean rocketIsBroken = new Random().nextBoolean();
            Rocket rocket = new Rocket("США", "белая", rocketIsBroken);

            System.out.println("Экспедиция находится на " + moon.type()+"\n");
            pill.diagnose(neznaika);

            znaika.giveOrder("никому не выходить из пещеры, чтобы не подвергаться лишний раз действию космических лучей");

            if (!rocket.isBroken()) {
                System.out.println("\nРакета исправна. Доставляем " + neznaika.getName() + " к команде.");

                neznaika.takeOff();
            } else {
                System.out.println("\nРакета повреждена. " + neznaika.getName() + " остаётся в " + neznaika.getPosition() + ".");
            }
            System.out.println("\n"+znaika.getName()+" отправился в обратный путь в сопровождении "+fuxia.getName()+", "+seledochka.getName()+" и профессора" +zvezdochkin.getName()+".");

            Citizen reckless = new Citizen("Неосторожный", 10.0, null, Sex.MALE, moon, Position.SURFACE);
            if (reckless.isOnSurface() && !reckless.isSpaceSuitOn()) {
                throw new RadiationExposureException(reckless, new SpaceRay());
            }

        } catch (RadiationExposureException e) {
            System.err.println("\n" + e.getMessage());
        }
    }
}