package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;

/**
 * Главный класс приложения для демонстрации работы интернет-магазина
 * Требования задания: все методы должны быть продемонстрированы по сценарию
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация работы интернет-магазина SkyShop ===\n");

        // 1. СОЗДАНИЕ ТОВАРОВ
        System.out.println("1. Создание товаров:");
        Product apple = new Product("Яблоко", 50);
        Product banana = new Product("Банан", 30);
        Product orange = new Product("Апельсин", 40);
        Product milk = new Product("Молоко", 80);
        Product bread = new Product("Хлеб", 25);
        Product cheese = new Product("Сыр", 120); // Шестой товар для теста переполнения

        System.out.println("   Создано 6 товаров для тестирования\n");

        // 2. СОЗДАНИЕ КОРЗИНЫ
        System.out.println("2. Создание корзины:");
        ProductBasket basket = new ProductBasket();
        System.out.println("   Корзина создана (максимум 5 товаров)\n");

        // 3. ДОБАВЛЕНИЕ ПРОДУКТОВ В КОРЗИНУ
        System.out.println("3. Добавление продуктов в корзину:");
        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);
        basket.addProduct(bread);
        System.out.println("   Добавлено 5 товаров\n");

        // 4. ПОПЫТКА ДОБАВЛЕНИЯ В ЗАПОЛНЕННУЮ КОРЗИНУ
        System.out.println("4. Попытка добавления продукта в заполненную корзину:");
        basket.addProduct(cheese); // Должно вывести "Невозможно добавить продукт"
        System.out.println();

        // 5. ПЕЧАТЬ СОДЕРЖИМОГО КОРЗИНЫ С НЕСКОЛЬКИМИ ТОВАРАМИ
        System.out.println("5. Печать содержимого корзины с несколькими товарами:");
        basket.printContents();
        System.out.println();

        // 6. ПОЛУЧЕНИЕ СТОИМОСТИ КОРЗИНЫ С НЕСКОЛЬКИМИ ТОВАРАМИ
        System.out.println("6. Получение стоимости корзины:");
        int totalCost = basket.getTotalCost();
        System.out.println("   Общая стоимость корзины: " + totalCost + "\n");

        // 7. ПОИСК ТОВАРА, КОТОРЫЙ ЕСТЬ В КОРЗИНЕ
        System.out.println("7. Поиск товара, который есть в корзине:");
        String searchProduct1 = "Яблоко";
        boolean found1 = basket.containsProduct(searchProduct1);
        System.out.println("   Есть ли \"" + searchProduct1 + "\" в корзине? " + found1 + "\n");

        // 8. ПОИСК ТОВАРА, КОТОРОГО НЕТ В КОРЗИНЕ
        System.out.println("8. Поиск товара, которого нет в корзине:");
        String searchProduct2 = "Колбаса";
        boolean found2 = basket.containsProduct(searchProduct2);
        System.out.println("   Есть ли \"" + searchProduct2 + "\" в корзине? " + found2 + "\n");

        // 9. ОЧИСТКА КОРЗИНЫ
        System.out.println("9. Очистка корзины:");
        basket.clearBasket();
        System.out.println("   Корзина очищена\n");

        // 10. ПЕЧАТЬ СОДЕРЖИМОГО ПУСТОЙ КОРЗИНЫ
        System.out.println("10. Печать содержимого пустой корзины:");
        basket.printContents();
        System.out.println();

        // 11. ПОЛУЧЕНИЕ СТОИМОСТИ ПУСТОЙ КОРЗИНЫ
        System.out.println("11. Получение стоимости пустой корзины:");
        int emptyCost = basket.getTotalCost();
        System.out.println("   Общая стоимость пустой корзины: " + emptyCost + "\n");

        // 12. ПОИСК ТОВАРА ПО ИМЕНИ В ПУСТОЙ КОРЗИНЕ
        System.out.println("12. Поиск товара по имени в пустой корзине:");
        boolean found3 = basket.containsProduct("Яблоко");
        System.out.println("   Есть ли \"Яблоко\" в пустой корзине? " + found3 + "\n");

        System.out.println("=== Все методы корзины успешно продемонстрированы ===");

        // ДОПОЛНИТЕЛЬНАЯ ДЕМОНСТРАЦИЯ (не обязательно, но полезно)
        System.out.println("\n\n=== Дополнительная демонстрация работы ===");
        System.out.println("Создаем вторую корзину для тестирования:");

        ProductBasket basket2 = new ProductBasket();
        basket2.addProduct(new Product("Шоколад", 90));
        basket2.addProduct(new Product("Печенье", 45));
        basket2.addProduct(new Product("Вода", 25));

        System.out.println("\nСодержимое второй корзины:");
        basket2.printContents();

        System.out.println("\nПроверяем наличие товаров во второй корзине:");
        System.out.println("Есть ли 'Шоколад'? " + basket2.containsProduct("Шоколад"));
        System.out.println("Есть ли 'Кофе'? " + basket2.containsProduct("Кофе"));
    }
}