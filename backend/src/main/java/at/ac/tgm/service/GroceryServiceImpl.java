package at.ac.tgm.service;

import at.ac.tgm.converter.GroceryConverter;
import at.ac.tgm.dto.GroceryItemDto;
import at.ac.tgm.dto.GroceryListDto;
import at.ac.tgm.entity.GroceryItemEntity;
import at.ac.tgm.repository.GroceryItemRepository;
import at.ac.tgm.repository.GroceryListRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

/**
 * Geschäftslogik zur Verwaltung der Artikel und Einkaufslisten mit Speicherung in der Datenbank.
 * Durch @Transactional wird erst beim Verlassen einer Methode committet (bei einer Exception: Rollback).
 */
@Service
@Transactional
public class GroceryServiceImpl implements GroceryService {
    private final GroceryItemRepository itemRepository;
    private final GroceryListRepository listRepository;
    private final GroceryConverter converter;

    public GroceryServiceImpl(GroceryItemRepository itemRepository, GroceryListRepository listRepository,
                              GroceryConverter converter) {
        this.itemRepository = itemRepository;
        this.listRepository = listRepository;
        this.converter = converter;
    }

    @Override
    public GroceryItemDto createGroceryItem(GroceryItemDto groceryItemDto) {
        GroceryItemEntity saved = itemRepository.save(converter.toEntity(groceryItemDto));
        // Rückgabe-Entity der Datenbank verwenden, da erst sie die generierte id enthält
        return converter.toDto(saved);
    }

    @Override
    public GroceryItemDto updateGroceryItem(GroceryItemDto groceryItemDto) {
        // save würde bei unbekannter id einen neuen Artikel anlegen, daher vorher prüfen
        if (!itemRepository.existsById(groceryItemDto.getId())) {
            throw new NoSuchElementException("Artikel mit id " + groceryItemDto.getId() + " nicht gefunden");
        }
        GroceryItemEntity saved = itemRepository.save(converter.toEntity(groceryItemDto));
        return converter.toDto(saved);
    }

    @Override
    public GroceryItemDto patchGroceryItem(Long id, boolean collected) {
        GroceryItemEntity entity = itemRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Artikel mit id " + id + " nicht gefunden"));
        entity.setCollected(collected);
        // kein save nötig: Hibernate speichert die Änderung beim Commit automatisch (Dirty Checking)
        return converter.toDto(entity);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroceryItemDto> getGroceryItems() {
        return converter.toDtoList(itemRepository.findAll());
    }

    @Override
    @Transactional(readOnly = true)
    public Optional<GroceryItemDto> getGroceryItem(Long id) {
        return itemRepository.findById(id).map(converter::toDto);
    }

    @Override
    public void deleteGroceryItem(Long id) {
        if (id == null) {
            itemRepository.deleteAll();
            return;
        }
        // deleteById wirft bei unbekannter id keinen Fehler, daher vorher prüfen (für 404)
        if (!itemRepository.existsById(id)) {
            throw new NoSuchElementException("Artikel mit id " + id + " nicht gefunden");
        }
        itemRepository.deleteById(id);
    }

    @Override
    @Transactional(readOnly = true)
    public List<GroceryListDto> getGroceryLists() {
        return converter.toListDtoList(listRepository.findAll());
    }
}
