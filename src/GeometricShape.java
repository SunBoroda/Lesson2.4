import java.util.Arrays;
import java.util.List;

// Интерфейс геометрической фигуры
public interface GeometricShape {
    // Методы для получения цветов (абстрактные, так как задаются индивидуально)
    String getFillColor();
    String getBorderColor();

    /**
     * Базовый дефолтный метод расчёта периметра.
     * По умолчанию возвращает 0. Реализующие классы обязаны переопределить его
     * под свою формулу, что демонстрирует механизм default-методов в интерфейсах.
     */
    default double calculatePerimeter() {
        return 0.0;
    }

    /**
     * Базовый дефолтный метод расчёта площади.
     */
    default double calculateArea() {
        return 0.0;
    }

    /**
     * Дефолтный метод форматирования и вывода характеристик в консоль.
     * Использует абстрактные/переопределённые методы интерфейса.
     */
    default void printInfo() {
        System.out.printf("[Периметр: %.2f, Площадь: %.2f, Цвет фона: %s, Цвет границ: %s]%n",
                calculatePerimeter(), calculateArea(), getFillColor(), getBorderColor());
    }
}

// === РЕАЛИЗАЦИИ ФИГУР ===

class Circle implements GeometricShape {
    private final double radius;
    private final String fillColor;
    private final String borderColor;

    public Circle(double radius, String fillColor, String borderColor) {
        if (radius <= 0) throw new IllegalArgumentException("Радиус должен быть > 0");
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override public String getFillColor() { return fillColor; }
    @Override public String getBorderColor() { return borderColor; }

    @Override public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override public double calculateArea() {
        return Math.PI * Math.pow(radius, 2);
    }
}

class Rectangle implements GeometricShape {
    private final double width;
    private final double height;
    private final String fillColor;
    private final String borderColor;

    public Rectangle(double width, double height, String fillColor, String borderColor) {
        if (width <= 0 || height <= 0) throw new IllegalArgumentException("Стороны должны быть > 0");
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    @Override public String getFillColor() { return fillColor; }
    @Override public String getBorderColor() { return borderColor; }

    @Override public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override public double calculateArea() {
        return width * height;
    }
}

class Triangle implements GeometricShape {
    private final double a, b, c;
    private final String fillColor;
    private final String borderColor;

    public Triangle(double a, double b, double c, String fillColor, String borderColor) {
        if (!isValidTriangle(a, b, c)) {
            throw new IllegalArgumentException("Стороны не образуют треугольник");
        }
        this.a = a; this.b = b; this.c = c;
        this.fillColor = fillColor; this.borderColor = borderColor;
    }

    private boolean isValidTriangle(double a, double b, double c) {
        return (a + b > c) && (a + c > b) && (b + c > a);
    }

    @Override public String getFillColor() { return fillColor; }
    @Override public String getBorderColor() { return borderColor; }

    @Override public double calculatePerimeter() {
        return a + b + c;
    }

    @Override public double calculateArea() {
        double p = calculatePerimeter() / 2.0; // полупериметр
        return Math.sqrt(p * (p - a) * (p - b) * (p - c)); // формула Герона
    }
}