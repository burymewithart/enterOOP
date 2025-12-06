package org.skypro.skyshop;

import org.skypro.skyshop.product.Product;
import org.skypro.skyshop.basket.ProductBasket;

/**
 * Главный класс приложения для демонстрации работы интернет-магазина
 */
public class App {
    public static void main(String[] args) {
        System.out.println("=== Демонстрация работы интернет-магазина SkyShop ===\n");

        // Создание товаров
        Product apple = new Product("Яблоко", 50);
        Product banana = new Product("Банан", 30);
        Product orange = new Product("Апельсин", 40);
        Product milk = new Product("Молоко", 80);
        Product bread = new Product("Хлеб", 25);
        Product cheese = new Product("Сыр", 120); // Шестой товар для теста переполнения

        // Создание корзины
        ProductBasket basket = new ProductBasket();

        System.out.println("1. Добавление продуктов в корзину:");
        basket.addProduct(apple);
        basket.addProduct(banana);
        basket.addProduct(orange);
        basket.addProduct(milk);
        basket.addProduct(bread);

        System.out.println("\n2. Попытка добавления продукта в заполненную корзину:");
        basket.addProduct(cheese); // Должно вывести "Невозможно добавить продукт"

        System.out.println("\n3. Печать содержимого корзины с несколькими товарами:");
        basket.printContents();

        System.out.println("\n4. Получение стоимости корзины:");
        System.out.println("Общая стоимость: " + basket.getTotalCost());

        System.out.println("\n5. Поиск товара, который есть в корзине:");
        String searchProduct1 = "Яблоко";
        System.out.println("Есть ли \"" + searchProduct1 + "\" в корзине? " + basket.containsProduct(searchProduct1));

        System.out.println("\n6. Поиск товара, которого нет в корзине:");
        String searchProduct2 = "Колбаса";
        System.out.println("Есть ли \"" + searchProduct2 + "\" в корзине? " + basket.containsProduct(searchProduct2));

        System.out.println("\n7. Очистка корзины:");
        basket.clearBasket();

        System.out.println("\n8. Печать содержимого пустой корзины:");
        basket.printContents();

        System.out.println("\n9. Получение стоимости пустой корзины:");
        System.out.println("Общая стоимость пустой корзины: " + basket.getTotalCost());

        System.out.println("\n10. Поиск товара по имени в пустой корзине:");
        System.out.println("Есть ли \"Яблоко\" в пустой корзине? " + basket.containsProduct("Яблоко"));

        System.out.println("\n=== Демонстрация завершена ===");

        // Дополнительная демонстрация с другой корзиной
        System.out.println("\n\n=== Дополнительная демонстрация ===");
        ProductBasket basket2 = new ProductBasket();
        basket2.addProduct(new Product("Шоколад", 90));
        basket2.addProduct(new Product("Печенье", 45));
        System.out.println("Содержимое второй корзины:");
        basket2.printContents();
    }
}
