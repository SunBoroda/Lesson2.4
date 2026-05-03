public class Animal {
    protected String name;
    protected int runLimit;
    protected int swimLimit;

    protected static int totalAnimals = 0;
    protected static int totalCats = 0;
    protected static int totalDogs = 0;

    public Animal(String name, int runLimit, int swimLimit) {
        this.name = name;
        this.runLimit = runLimit;
        this.swimLimit = swimLimit;
        totalAnimals++;
    }

    public void run(int distance) {
        if (distance <= runLimit) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м.");
        }
    }

    public void swim(int distance) {
        if (distance <= swimLimit) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не смог проплыть " + distance + " м.");
        }
    }

    public String getName() { return name; }

    public static int getTotalAnimals() { return totalAnimals; }
    public static int getTotalCats() { return totalCats; }
    public static int getTotalDogs() { return totalDogs; }
}

// Класс Кот
class Cat extends Animal {
    private boolean isFull = false;
    private final int appetite = 10; // Условное количество еды для насыщения одного кота

    public Cat(String name) {
        super(name, 200, 0); // Кот бежит до 200м, плавать не умеет (0м)
        totalCats++;
    }

    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать!");
    }

    public void eat(Bowl bowl) {
        if (isFull) {
            System.out.println(name + " уже сыт.");
            return;
        }
        if (bowl.getFood() >= appetite) {
            bowl.takeFood(appetite);
            isFull = true;
            System.out.println(name + " поел и насытился.");
        } else {
            System.out.println(name + " не стал есть, еды в миске не хватило.");
        }
    }

    public boolean isFull() { return isFull; }
}

// Класс Собака
class Dog extends Animal {
    public Dog(String name) {
        super(name, 500, 10); // Собака бежит до 500м, плывет до 10м
        totalDogs++;
    }
}

// Класс Миска
class Bowl {
    private int foodAmount;

    public Bowl(int initialFood) {
        this.foodAmount = Math.max(0, initialFood);
    }

    public int getFood() { return foodAmount; }

    // Метод добавления еды
    public void addFood(int amount) {
        if (amount > 0) {
            foodAmount += amount;
            System.out.println("В миску добавили " + amount + " еды. Теперь: " + foodAmount);
        } else {
            System.out.println("Нельзя добавить отрицательное количество еды.");
        }
    }
    public boolean takeFood(int amount) {
        if (amount <= foodAmount) {
            foodAmount -= amount;
            return true;
        }
        return false;
    }
}

