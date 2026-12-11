package at.ac.tgm.controller;

import at.ac.tgm.dto.GroceryItemDto;
import at.ac.tgm.service.GroceryService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * REST-Endpunkte zur Verwaltung der Artikel einer Einkaufsliste
 *
 * @author Filip Mladenovic
 * @version 2026-10-20
 */
@RestController
@RequestMapping("/api/grocery/item")
public class GroceryItemController {
    private final GroceryService groceryService;

    /**
     * Der Service wird von Spring über das Interface injiziert (Constructor Injection),
     * d.h. die Implementierung (aktuell GroceryServiceMock) ist austauschbar.
     *
     * @param groceryService Geschäftslogik zur Verwaltung der Artikel
     */
    public GroceryItemController(GroceryService groceryService) {
        this.groceryService = groceryService;
    }

    /**
     * D: Liste aller Artikel abfragen
     *
     * @return 200 OK mit allen Artikeln oder 204 No Content, falls keine Artikel vorhanden sind
     */
    @GetMapping
    public ResponseEntity<List<GroceryItemDto>> getGroceryItems() {
        List<GroceryItemDto> items = groceryService.getGroceryItems();
        if (items.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(items);
    }

    /**
     * E: Artikel mit angegebener Id abfragen
     *
     * @param id Id des gewünschten Artikels
     * @return 200 OK mit dem gefundenen Artikel
     * @throws NoSuchElementException wenn kein Artikel mit der Id existiert (404 Not Found)
     */
    @GetMapping("/{id}")
    public ResponseEntity<GroceryItemDto> getGroceryItem(@PathVariable Long id) {
        GroceryItemDto item = groceryService.getGroceryItem(id)
                .orElseThrow(() -> new NoSuchElementException("Artikel mit id " + id + " nicht gefunden"));
        return ResponseEntity.ok(item);
    }

    /**
     * A: Artikel erstellen
     *
     * @param item Zu erstellender Artikel; id muss null sein, name darf nicht leer und maximal 255 Zeichen lang sein
     * @return 201 Created mit dem erstellten Artikel inklusive generierter id
     * @throws IllegalArgumentException wenn die id nicht null ist (400 Bad Request)
     */
    @PostMapping
    public ResponseEntity<GroceryItemDto> createGroceryItem(@RequestBody @Valid GroceryItemDto item) {
        if (item.getId() != null) {
            throw new IllegalArgumentException("id muss beim Erstellen null sein");
        }
        item.correctErrors();
        return ResponseEntity.status(HttpStatus.CREATED).body(groceryService.createGroceryItem(item));
    }

    /**
     * B: Artikel vollständig aktualisieren
     *
     * @param item Zu aktualisierender Artikel; id darf nicht null sein, name darf nicht leer und maximal 255 Zeichen lang sein
     * @return 200 OK mit dem aktualisierten Artikel
     * @throws IllegalArgumentException wenn die id null ist (400 Bad Request)
     * @throws NoSuchElementException   wenn kein Artikel mit der id existiert (404 Not Found)
     */
    @PutMapping
    public ResponseEntity<GroceryItemDto> updateGroceryItem(@RequestBody @Valid GroceryItemDto item) {
        if (item.getId() == null) {
            throw new IllegalArgumentException("id darf beim Aktualisieren nicht null sein");
        }
        item.correctErrors();
        return ResponseEntity.ok(groceryService.updateGroceryItem(item));
    }

    /**
     * C: Artikel zum Teil aktualisieren (nur der collected-Wert)
     *
     * @param id        Id des Artikels
     * @param collected Zu setzender collected-Wert
     * @return 200 OK mit dem gesamten aktualisierten Artikel
     * @throws NoSuchElementException wenn kein Artikel mit der id existiert (404 Not Found)
     */
    @PatchMapping("/{id}")
    public ResponseEntity<GroceryItemDto> patchGroceryItem(@PathVariable Long id, @RequestParam boolean collected) {
        return ResponseEntity.ok(groceryService.patchGroceryItem(id, collected));
    }

    /**
     * F: Artikel mit der übergebenen Id oder alle löschen
     *
     * @param id Id des zu löschenden Artikels oder keine Id (null), um alle Artikel zu löschen
     * @return 200 OK ohne Body
     * @throws NoSuchElementException wenn kein Artikel mit der id existiert (404 Not Found)
     */
    @DeleteMapping({"", "/{id}"})
    public ResponseEntity<Void> deleteGroceryItem(@PathVariable(required = false) Long id) {
        groceryService.deleteGroceryItem(id);
        return ResponseEntity.ok().build();
    }
}
