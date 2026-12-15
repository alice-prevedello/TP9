package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class DernierTourTest {

	private DernierTour dernierTour;

	@BeforeEach
	void setUp() {
		dernierTour = new DernierTour();
	}

	@Test
	void tourNormalSansBonus() {
		dernierTour.enregistreLancer(4);
		assertFalse(dernierTour.estTermine());
		dernierTour.enregistreLancer(5);
		assertTrue(dernierTour.estTermine());
		assertEquals(9, dernierTour.scoreCumule());
	}

	@Test
	void spareAvecTroisiemeLancer() {
		dernierTour.enregistreLancer(7);
		dernierTour.enregistreLancer(3);
		assertFalse(dernierTour.estTermine());
		dernierTour.enregistreLancer(6);
		assertTrue(dernierTour.estTermine());
		assertEquals(16, dernierTour.scoreCumule());
	}

	@Test
	void troisStrikes() {
		dernierTour.enregistreLancer(10);
		assertFalse(dernierTour.estTermine());
		dernierTour.enregistreLancer(10);
		assertFalse(dernierTour.estTermine());
		dernierTour.enregistreLancer(10);
		assertTrue(dernierTour.estTermine());
		assertEquals(30, dernierTour.scoreCumule());
	}

	@Test
	void bonusPourStrikeSurDernierTour() {
		dernierTour.enregistreLancer(10);
		dernierTour.enregistreLancer(4);
		dernierTour.enregistreLancer(3);
		assertEquals(14, dernierTour.bonusPourStrike());
	}

	@Test
	void lancersInvalidesOuEnTrop() {
		assertThrows(IllegalArgumentException.class, () -> dernierTour.enregistreLancer(-1));

		dernierTour.enregistreLancer(10);
		dernierTour.enregistreLancer(10);
		dernierTour.enregistreLancer(10);
		assertThrows(IllegalStateException.class, () -> dernierTour.enregistreLancer(1));
	}

	@Test
	void testToString() {
		dernierTour.enregistreLancer(7);
		dernierTour.enregistreLancer(3);
		dernierTour.enregistreLancer(5);
		assertEquals("Tour n°10 (Lancer 1 : 7, Lancer 2 : 3), Lancer 3 : 5", dernierTour.toString());
	}
}