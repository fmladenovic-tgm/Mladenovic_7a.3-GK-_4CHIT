package at.ac.tgm.entity;

import jakarta.persistence.*;

/**
 * Datenbank-Abbild eines Artikels (Tabelle GROCERY_ITEM)
 */
@Entity
@Table(name = "grocery_item") // sonst würde die Tabelle GROCERY_ITEM_ENTITY heißen
public class GroceryItemEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) // BIGINT auto_increment primary key
    private Long id;

    @Column(nullable = false, length = 255) // wie @NotBlank und @Size(max = 255) im Dto
    private String name;

    @Column(nullable = false)
    private Integer amount;

    @Column(nullable = false)
    private Boolean collected;

    @Column(name = "list_id") // darf null sein
    private Long listId;

    public GroceryItemEntity() {
    }

    public GroceryItemEntity(Long id, String name, Integer amount, Boolean collected, Long listId) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.collected = collected;
        this.listId = listId;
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

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public Boolean getCollected() {
        return collected;
    }

    public void setCollected(Boolean collected) {
        this.collected = collected;
    }

    public Long getListId() {
        return listId;
    }

    public void setListId(Long listId) {
        this.listId = listId;
    }
}
