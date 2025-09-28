package kg.geeks.game.players;


import java.util.Random;


public class Loudman extends Hero {
    public Loudman(String name, int damage, int health){
        super(health, name, damage, SuperAbility.SKREAM);
    }
    @Override
    public void applySuperPower(Boss boss, Hero[] heroes) {
        Random random = new Random();

        int dinke1 = random.nextInt(6)+1;
        int dinke2 = random.nextInt(6)+1;

        System.out.println(this.getName()+ "Бросает кости:"+ dinke1 + "и" + dinke2);

        if (dinke1 == dinke2) {
            int damage = dinke1 * dinke2;
            boss.setHealth(boss.getHealth()-damage);
            System.out.println("Урон боссу! =" + damage);
        }else {
            int damage = dinke1+ dinke2;
            int index = random.nextInt(heroes.length);
            Hero teammate = heroes[index];

            if (teammate != this) {
                teammate.setHealth(teammate.getHealth() - damage);
                System.out.println("Урон союузнику !" + teammate.getName() + "=" + damage);
            }else {
                System.out.println("урон выпал сам лоудман - урон пропал ");
            }
        }
    }
}
