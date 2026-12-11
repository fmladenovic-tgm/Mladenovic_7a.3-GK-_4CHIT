package at.ac.tgm.entity;

import jakarta.persistence.*;

/**
 * Datenbank-Abbild einer Einkaufsliste (Tabelle GROCERY_LIST)
 */
@Entity
@Table(name = "grocery_list") // sonst würde die Tabelle GROCERY_LIST_ENTITY heißen
public class GroceryListEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // BIGINT auto_increment primary key
    private Long id;

    @Column(nullable = false, length = 255)
    private String name;

    public GroceryListEntity() {
    }

    public GroceryListEntity(Long id, String name) {
        this.id = id;
        this.name = name;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }
}
