package at.ac.tgm.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

@Schema(description = "[GK]")
public class GroceryItemDto {
    private Long id;

    @NotBlank(message = "darf nicht leer sein")
    @Size(max = 255, message = "darf maximal 255 Zeichen lang sein")
    private String name;

    private Integer amount;
    private Boolean collected;
    private Long listId;

    public GroceryItemDto() {
    }

    public GroceryItemDto(Long id, String name, Integer amount, Boolean collected, Long listId) {
        this.id = id;
        this.name = name;
        this.amount = amount;
        this.collected = collected;
        this.listId = listId;
    }

    /**
     * Korrigiert offensichtliche Fehler, anstatt dem Client einen Fehler zurückzuschicken:
     * <ul>
     *     <li>Leerzeichen vor und nach dem Namen werden entfernt</li>
     *     <li>amount == null oder 0 wird auf 1 gesetzt</li>
     *     <li>Negativer amount wird negiert</li>
     *     <li>collected == null wird auf false gesetzt</li>
     * </ul>
     * Muss nach der Validierung aufgerufen werden (name != null).
     */
    public void correctErrors() {
        if (name != null) {
            name = name.trim();
        }
        if (amount == null || amount == 0) {
            amount = 1;
        } else if (amount < 0) {
            amount = -amount;
        }
        if (collected == null) {
            collected = false;
        }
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
