// Точка входа
public class Main {
    public static void main(String[] args) {
        // 1. Тестирование бега и плавания
        Dog dogBobik = new Dog("Бобик");
        Cat catBarsik = new Cat("Барсик");

        dogBobik.run(150);
        dogBobik.swim(5);
        catBarsik.run(100);
        catBarsik.swim(5);

        System.out.println("\n--- Статистика создания ---");
        System.out.println("Котов: " + Animal.getTotalCats());
        System.out.println("Собак: " + Animal.getTotalDogs());
        System.out.println("Всего животных: " + Animal.getTotalAnimals());

        // 2. Тестирование кормления из одной миски
        System.out.println("\n--- Кормление котов ---");
        Cat[] cats = {new Cat("Мурка"), new Cat("Рыжик"), new Cat("Черныш")};
        Bowl bowl = new Bowl(25); // В миске 25 ед. еды

        System.out.println("В миске: " + bowl.getFood() + " ед.");
        for (Cat cat : cats) {
            cat.eat(bowl);
        }

        System.out.println("\nОстаток в миске: " + bowl.getFood() + " ед.");
        System.out.println("Состояние сытости:");
        for (Cat cat : cats) {
            System.out.println(cat.getName() + " -> " + (cat.isFull() ? "Сыт" : "Голоден"));
        }

        // 3. Досыпание еды
        System.out.println("\n--- Добавление корма ---");
        bowl.addFood(15);
        cats[2].eat(bowl); // Черныш пробует поесть снова
        System.out.println("Черныш теперь: " + (cats[2].isFull() ? "Сыт" : "Голоден"));
    }
}
