package at.ac.tgm.converter;

import at.ac.tgm.dto.GroceryItemDto;
import at.ac.tgm.dto.GroceryListDto;
import at.ac.tgm.entity.GroceryItemEntity;
import at.ac.tgm.entity.GroceryListEntity;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

/**
 * Wandelt zwischen Dtos (Controller-Schicht) und Entities (Datenbank-Schicht) um.
 */
@Component
public class GroceryConverter {

    /**
     * Artikel: Dto → Entity
     *
     * @param dto Artikel aus der Controller-Schicht
     * @return Entity für die Datenbank
     */
    public GroceryItemEntity toEntity(GroceryItemDto dto) {
        return new GroceryItemEntity(dto.getId(), dto.getName(), dto.getAmount(), dto.getCollected(), dto.getListId());
    }

    /**
     * Artikel: Entity → Dto
     *
     * @param entity Artikel aus der Datenbank
     * @return Dto für die Controller-Schicht
     */
    public GroceryItemDto toDto(GroceryItemEntity entity) {
        return new GroceryItemDto(entity.getId(), entity.getName(), entity.getAmount(), entity.getCollected(), entity.getListId());
    }

    /**
     * Artikel-Liste: Entities → Dtos (nutzt für jedes Element {@link #toDto(GroceryItemEntity)})
     *
     * @param entities Artikel aus der Datenbank
     * @return Dtos für die Controller-Schicht
     */
    public List<GroceryItemDto> toDtoList(List<GroceryItemEntity> entities) {
        List<GroceryItemDto> dtos = new ArrayList<>();
        for (GroceryItemEntity entity : entities) {
            dtos.add(toDto(entity));
        }
        return dtos;
    }

    /**
     * Einkaufsliste: Entity → Dto (items bleiben im GK null)
     *
     * @param entity Einkaufsliste aus der Datenbank
     * @return Dto für die Controller-Schicht
     */
    public GroceryListDto toDto(GroceryListEntity entity) {
        return new GroceryListDto(entity.getId(), entity.getName(), null);
    }

    /**
     * Einkaufslisten: Entities → Dtos (nutzt für jedes Element {@link #toDto(GroceryListEntity)})
     *
     * @param entities Einkaufslisten aus der Datenbank
     * @return Dtos für die Controller-Schicht
     */
    public List<GroceryListDto> toListDtoList(List<GroceryListEntity> entities) {
        List<GroceryListDto> dtos = new ArrayList<>();
        for (GroceryListEntity entity : entities) {
            dtos.add(toDto(entity));
        }
        return dtos;
    }
}
