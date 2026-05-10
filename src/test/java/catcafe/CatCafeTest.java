package catcafe;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CatCafeTest {

    private CatCafe cafe;

    @BeforeEach
    void setUp() {
        // Given: Ein frisches Cafe vor jedem Test
        cafe = new CatCafe();
    }

    @Test
    @DisplayName("Sollte die Anzahl der Katzen korrekt zählen")
    void shouldReturnCorrectCatCount() {
        // Given: Zwei Katzen werden erstellt
        FelineOverLord cat1 = new FelineOverLord("Minka", 3);
        FelineOverLord cat2 = new FelineOverLord("Luna", 5);

        // When: Katzen werden hinzugefügt
        cafe.addCat(cat1);
        cafe.addCat(cat2);

        // Then: Die Größe muss 2 sein
        assertEquals(2, cafe.getCatCount(), "Die Anzahl der Katzen im Cafe stimmt nicht.");
    }

    @Test
    @DisplayName("Sollte eine Katze exakt nach Namen finden")
    void shouldFindCatByName() {
        // Given: Eine Katze namens 'Morticia' existiert im Cafe
        FelineOverLord morticia = new FelineOverLord("Morticia", 3);
        cafe.addCat(morticia);

        // When: Nach 'Morticia' gesucht wird
        FelineOverLord result = cafe.getCatByName("Morticia");

        // Then: Die gefundene Katze muss 'Morticia' sein
        assertNotNull(result);
        assertEquals("Morticia", result.name());
    }

    @Test
    @DisplayName("Sollte null zurückgeben, wenn der Name nicht existiert")
    void shouldReturnNullIfNameNotFound() {
        // Given: Cafe hat Katzen, aber keine namens 'Garfield'
        cafe.addCat(new FelineOverLord("Minka", 3));

        // When: Nach 'Garfield' gesucht wird
        FelineOverLord result = cafe.getCatByName("Garfield");

        // Then: Das Ergebnis muss null sein
        assertNull(result, "Es sollte keine Katze gefunden werden.");
    }

    @Test
    @DisplayName("Sollte eine Katze im Gewichtsbereich finden (Grenzen testen)")
    void shouldFindCatWithinWeightLimits() {
        // Given: Eine Katze wiegt 4kg
        FelineOverLord cat = new FelineOverLord("Pummel", 4);
        cafe.addCat(cat);

        // When: Bereich [3, 5) abgefragt wird (3 inklusive, 5 exklusive)
        FelineOverLord result = cafe.getCatByWeight(3, 5);

        // Then: Die Katze muss gefunden werden
        assertNotNull(result);
        assertEquals(4, result.weight());
    }

    @Test
    @DisplayName("Sollte die untere Gewichtsgrenze (inclusive) korrekt behandeln")
    void shouldRespectInclusiveLowerWeightLimit() {
        // Given: Eine Katze wiegt exakt 3kg
        cafe.addCat(new FelineOverLord("Punktlandung", 3));

        // When: Bereich [3, 4) abgefragt wird
        FelineOverLord result = cafe.getCatByWeight(3, 4);

        // Then: Die Katze muss gefunden werden (da 3 inclusive ist)
        assertNotNull(result);
    }

    @Test
    @DisplayName("Sollte die obere Gewichtsgrenze (exclusive) korrekt behandeln")
    void shouldRespectExclusiveUpperWeightLimit() {
        // Given: Eine Katze wiegt exakt 5kg
        cafe.addCat(new FelineOverLord("Grenzgänger", 5));

        // When: Bereich [3, 5) abgefragt wird
        FelineOverLord result = cafe.getCatByWeight(3, 5);

        // Then: Es darf nichts gefunden werden (da 5 exclusive ist)
        assertNull(result, "Die obere Grenze sollte exklusiv sein.");
    }

    @Test
    @DisplayName("Sollte null liefern bei ungültigen Gewichtsbereichen")
    void shouldHandleInvalidWeightParameters() {
        // Given: Ein Cafe mit Katzen
        cafe.addCat(new FelineOverLord("Minka", 3));

        // When/Then: Min > Max oder Min < 0
        assertNull(cafe.getCatByWeight(10, 5), "Min > Max sollte null liefern.");
        assertNull(cafe.getCatByWeight(-1, 5), "Negatives Min sollte null liefern.");
    }

    @Test
    @DisplayName("Sollte null liefern wenn nach null-Name gesucht wird")
    void shouldHandleNullNameSearch() {
        // When: Suche nach null
        FelineOverLord result = cafe.getCatByName(null);

        // Then: Ergebnis muss null sein (Abbruchbedingung im Code)
        assertNull(result);
    }

    @Test
    @DisplayName("Sollte eine Exception werfen wenn eine null-Katze hinzugefügt wird")
    void shouldThrowExceptionWhenAddingNullCat() {
        // When/Then: requireNonNull sollte zuschlagen
        assertThrows(NullPointerException.class, () -> {
            cafe.addCat(null);
        });
    }

    @Test
    @DisplayName("Sollte bei leerem Cafe immer null liefern")
    void shouldReturnNullWhenCafeIsEmpty() {
        // Given: Cafe ist leer

        // When/Then
        assertNull(cafe.getCatByName("Minka"));
        assertNull(cafe.getCatByWeight(0, 100));
        assertEquals(0, cafe.getCatCount());
    }
}
