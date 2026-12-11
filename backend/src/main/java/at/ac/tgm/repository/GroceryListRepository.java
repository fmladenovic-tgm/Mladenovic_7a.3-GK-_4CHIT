package at.ac.tgm.repository;

import at.ac.tgm.entity.GroceryListEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Datenbankzugriff für Einkaufslisten. Die Implementierung erzeugt Spring Data JPA automatisch.
 */
@Repository
public interface GroceryListRepository extends JpaRepository<GroceryListEntity, Long> {
}
