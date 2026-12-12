package model;

import java.time.LocalDateTime;

public record Product(int id, String code, String name, ProductCategory category, double price, int stock, boolean isActive, LocalDateTime createdAt) {

}
