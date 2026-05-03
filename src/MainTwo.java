import java.util.Arrays;
import java.util.List;

public class MainTwo {
    public static void main(String[] args) {
        List<GeometricShape> shapes = Arrays.asList(
                new Circle(5.0, "Красный", "Чёрный"),
                new Rectangle(4.0, 6.0, "Синий", "Серый"),
                new Triangle(3.0, 4.0, 5.0, "Зелёный", "Белый")
        );

        System.out.println("--- Характеристики фигур ---");
        for (GeometricShape shape : shapes) {
            shape.printInfo(); // Вызов дефолтного метода интерфейса
        }
    }
}