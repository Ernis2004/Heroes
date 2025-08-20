public class Hero {
    private int health;
    private int damage;
    private String superAbility;

    // Конструктор с тремя параметрами
    public Hero(int health, int damage, String superAbility) {
        this.health = health;
        this.damage = damage;
        this.superAbility = superAbility;
    }

    // Конструктор только с двумя параметрами
    public Hero(int health, int damage) {
        this.health = health;
        this.damage = damage;
        this.superAbility = "None";
    }

    // Геттеры
    public int getHealth() {
        return health;
    }

    public int getDamage() {
        return damage;
    }

    public String getSuperAbility() {
        return superAbility;
    }

    public static class Boss {
        private int health;
        private int damage;
        private String defenseType;

        // Геттеры
        public int getHealth() {
            return health;
        }

        public int getDamage() {
            return damage;
        }

        public String getDefenseType() {
            return defenseType;
        }

        // Сеттеры
        public void setHealth(int health) {
            this.health = health;
        }

        public void setDamage(int damage) {
            this.damage = damage;
        }

        public void setDefenseType(String defenseType) {
            this.defenseType = defenseType;
        }

        public static class Main {
            public static void main(String[] args) {
                // Создание босса и задание всех свойств
                Boss boss = new Boss();
                boss.setHealth(1000);
                boss.setDamage(150);
                boss.setDefenseType("Magic Shield");

                // Печать информации о боссе
                System.out.println("Hero.Boss Info:");
                System.out.println("Health: " + boss.getHealth());
                System.out.println("Damage: " + boss.getDamage());
                System.out.println("Defense Type: " + boss.getDefenseType());

                System.out.println("\nHeroes Info:");

                // Создание героев и вывод их информации
                Hero[] heroes = createHeroes();
                for (Hero hero : heroes) {
                    System.out.println("Health: " + hero.getHealth() +
                            ", Damage: " + hero.getDamage() +
                            ", Super Ability: " + hero.getSuperAbility());
                }
            }

            // Метод для создания героев
            public static Hero[] createHeroes() {
                Hero hero1 = new Hero(250, 30, "Fireball");
                Hero hero2 = new Hero(300, 25); // суперспособность будет "None"
                Hero hero3 = new Hero(200, 40, "Invisibility");

                return new Hero[0];
            }
        }
    }
}

