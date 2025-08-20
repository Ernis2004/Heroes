public class main {
    public static class Main {
        public static void main(String[] args) {
            // Создание босса и задание всех свойств
            Hero.Boss boss = new Hero.Boss();
            boss.setHealth(1000);
            boss.setDamage(150);
            boss.setDefenseType("Magic Shield");

            // Печать информации о боссе
            System.out.println("Hero.Boss Info:");
            System.out.println("Health: " + boss.getHealth());
            System.out.println("Damage: " + boss.getDamage());
            System.out.println("Defense Type: " + boss.getDefenseType());

            System.out.println("\nHeroes Info:");
            Hero[] heroes = createHeroes();
            for (Hero hero : heroes) {
                System.out.println("Health: " + hero.getHealth() +
                        ", Damage: " + hero.getDamage() +
                        ", Super Ability: " + hero.getSuperAbility());
            }
        }

        // Метод для создания героев
        public static Hero[] createHeroes() {
            Hero hero2 = new Hero(300, 25);
            Hero hero3 = new Hero(200, 40, "Invisibility");
            return new Hero[2];
        }
    }
}

