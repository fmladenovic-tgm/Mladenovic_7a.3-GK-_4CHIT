package at.ac.tgm.repository;

import at.ac.tgm.entity.GroceryItemEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Datenbankzugriff für Artikel. Die Implementierung (save, findById, findAll, deleteById, ...)
 * erzeugt Spring Data JPA automatisch.
 */
@Repository
public interface GroceryItemRepository extends JpaRepository<GroceryItemEntity, Long> {
}
