package org.skypro.skyshop.basket;

import org.skypro.skyshop.product.Product;

/**
 * Класс корзины для хранения товаров.
 * Корзина может содержать до 5 товаров.
 */
public class ProductBasket {
    private final Product[] products;
    private int itemCount;

    /**
     * Конструктор корзины. Создает пустую корзину.
     */
    public ProductBasket() {
        this.products = new Product[5];
        this.itemCount = 0;
    }

    /**
     * Добавить товар в корзину
     * @param product товар для добавления
     */
    public void addProduct(Product product) {
        if (itemCount >= products.length) {
            System.out.println("Невозможно добавить продукт");
            return;
        }

        products[itemCount] = product;
        itemCount++;
    }

    /**
     * Получить общую стоимость всех товаров в корзине
     * @return общая стоимость корзины
     */
    public int getTotalCost() {
        int total = 0;
        for (int i = 0; i < itemCount; i++) {
            total += products[i].getPrice();
        }
        return total;
    }

    /**
     * Вывести содержимое корзины в консоль
     */
    public void printContents() {
        if (itemCount == 0) {
            System.out.println("в корзине пусто");
            return;
        }

        for (int i = 0; i < itemCount; i++) {
            System.out.println(products[i].getName() + ": " + products[i].getPrice());
        }

        System.out.println("Итого: " + getTotalCost());
    }

    /**
     * Проверить наличие товара в корзине по имени
     * @param productName название товара для поиска
     * @return true если товар найден, false если нет
     */
    public boolean containsProduct(String productName) {
        for (int i = 0; i < itemCount; i++) {
            if (products[i].getName().equalsIgnoreCase(productName)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Очистить корзину (удалить все товары)
     */
    public void clearBasket() {
        for (int i = 0; i < products.length; i++) {
            products[i] = null;
        }
        itemCount = 0;
    }
}