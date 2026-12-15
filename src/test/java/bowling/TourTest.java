package bowling;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;
import org.junit.jupiter.api.Test;

class TourTest {

	@Test
	void creationTourInvalide() {
		Tour suivant = new DernierTour();
		assertThrows(IllegalArgumentException.class, () -> new Tour(0, suivant));
		assertThrows(IllegalArgumentException.class, () -> new Tour(10, suivant));
		assertThrows(IllegalArgumentException.class, () -> new Tour(5, null));
	}

	@Test
	void lancerInvalide() {
		Tour tour = new Tour(1, new DernierTour());
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(-1));
		tour.enregistreLancer(7);
		assertThrows(IllegalArgumentException.class, () -> tour.enregistreLancer(4));
	}

	@Test
	void tropDeLancersDansUnTourNormal() {
		Tour tour = new Tour(1, new DernierTour());
		tour.enregistreLancer(3);
		tour.enregistreLancer(4);
		assertTrue(tour.estTermine());
		assertThrows(IllegalStateException.class, () -> tour.enregistreLancer(1));
	}

	@Test
	void strikeEtSpare() {
		Tour tourStrike = new Tour(1, new DernierTour());
		tourStrike.enregistreLancer(10);
		assertTrue(tourStrike.estUnStrike());
		assertTrue(tourStrike.estTermine());

		Tour tourSpare = new Tour(2, new DernierTour());
		tourSpare.enregistreLancer(6);
		assertFalse(tourSpare.estTermine());
		tourSpare.enregistreLancer(4);
		assertTrue(tourSpare.estUnSpare());
		assertTrue(tourSpare.estTermine());
	}

	@Test
	void testToString() {
		Tour tour = new Tour(1, new DernierTour());
		tour.enregistreLancer(4);
		tour.enregistreLancer(3);
		assertEquals("Tour n°1 (Lancer 1 : 4, Lancer 2 : 3)", tour.toString());
	}
}