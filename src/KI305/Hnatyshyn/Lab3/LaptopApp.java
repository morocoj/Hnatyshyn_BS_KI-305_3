package KI305.Hnatyshyn.Lab3;

import java.io.FileNotFoundException;

/**
 * Клас-драйвер для запуску і тестування.
 */
public class LaptopApp {
    public static void main(String[] args) throws FileNotFoundException {
        // Створюємо ноутбук
        Laptop myLaptop = new Laptop("Apple M2", 3.5, 16, 512, 1.4);

        // Тестуємо методи
        myLaptop.openLid();       // Відкриваємо кришку
        myLaptop.turnOn();        // Вмикаємо
        myLaptop.checkBattery();  // Перевіряємо заряд

        myLaptop.closeLid();             // Закриваємо кришку
        myLaptop.carry("Університет");   // Несемо

        // Завершуємо роботу
        myLaptop.dispose();
    }
}