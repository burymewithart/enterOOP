package org.skypro.skyshop.product;

/**
 * Класс, представляющий товар в магазине.
 * Товар имеет название и стоимость.
 * Объект класса является неизменяемым (immutable).
 */
public class Product {
    private final String name;
    private final int price;

    /**
     * Конструктор товара
     * @param name название товара
     * @param price стоимость товара (в целых числах)
     */
    public Product(String name, int price) {
        this.name = name;
        this.price = price;
    }

    /**
     * Получить название товара
     * @return название товара
     */
    public String getName() {
        return name;
    }

    /**
     * Получить стоимость товара
     * @return стоимость товара
     */
    public int getPrice() {
        return price;
    }
}