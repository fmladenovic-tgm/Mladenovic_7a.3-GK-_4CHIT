package at.ac.tgm.controller;

import at.ac.tgm.dto.GroceryListDto;
import at.ac.tgm.service.GroceryService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/**
 * REST-Endpunkte zur Abfrage der Einkaufslisten
 *
 * @author Filip Mladenovic
 * @version 2026-10-20
 */
@RestController
@RequestMapping("/api/grocery/list")
public class GroceryListController {
    private final GroceryService groceryService;

    /**
     * Der Service wird von Spring über das Interface injiziert (Constructor Injection).
     *
     * @param groceryService Geschäftslogik zur Verwaltung der Einkaufslisten
     */
    public GroceryListController(GroceryService groceryService) {
        this.groceryService = groceryService;
    }

    /**
     * G: Liste aller Einkaufslisten abfragen
     *
     * @return 200 OK mit allen Einkaufslisten oder 204 No Content, falls keine Einkaufslisten vorhanden sind
     */
    @GetMapping
    public ResponseEntity<List<GroceryListDto>> getGroceryLists() {
        List<GroceryListDto> lists = groceryService.getGroceryLists();
        if (lists.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(lists);
    }
}
