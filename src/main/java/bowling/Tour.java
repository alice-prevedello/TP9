package bowling;

public class Tour {

	protected int numero;
	protected int quillesAbattuesLancer1 = 0;
	protected int quillesAbattuesLancer2 = 0;
	protected int boulesLancees = 0;

	protected Tour suivant;

	protected Tour() {
	}


	public Tour(int number, Tour next) {
		if (number < 1 || number > 9) {
			throw new IllegalArgumentException("Un tour normal doit être numéroté entre 1 et 9");
		}
		if (next == null) {
			throw new IllegalArgumentException("Un tour normal doit obligatoirement avoir un tour suivant");
		}

		this.numero = number;
		this.suivant = next;
	}


	public int getBoulesLancees() {
		return boulesLancees;
	}

	public int getNumero() {
		return numero;
	}

	public boolean estTermine() {
		return estUnStrike() || (boulesLancees == 2);
	}


	void enregistreLancer(int combien) {
		if (combien < 0) {
			throw new IllegalArgumentException("Le nombre de quilles ne peut pas être négatif");
		}
		if ((combien + quillesAbattuesLancer1) > 10) {
			throw new IllegalArgumentException("Le total de quilles abattues sur un tour ne peut pas dépasser 10");
		}
		if (boulesLancees > 1) {
			throw new IllegalStateException("Impossible d'effectuer plus de deux lancers sur un tour normal");
		}

		boulesLancees++;
		if (boulesLancees == 1) {
			quillesAbattuesLancer1 = combien;
		} else if (boulesLancees == 2) {
			quillesAbattuesLancer2 = combien;
		}
	}


	boolean estUnStrike() {
		return quillesAbattuesLancer1 == 10;
	}

	boolean estUnSpare() {
		return (quillesAbattuesLancer1 + quillesAbattuesLancer2) == 10;
	}

	int bonusPourSpare() {
		return quillesAbattuesLancer1;
	}

	int bonusPourStrike() {
		if (estUnStrike()) {
			return quillesAbattuesLancer1 + suivant.bonusPourSpare();
		} else {
			return quillesAbattuesLancer1 + quillesAbattuesLancer2;
		}
	}

	int scoreCumule() {
		int scoreDeCeTour;
		if (estUnStrike()) {
			scoreDeCeTour = 10 + suivant.bonusPourStrike();
		} else if (estUnSpare()) {
			scoreDeCeTour = 10 + suivant.bonusPourSpare();
		} else {
			scoreDeCeTour = quillesAbattuesLancer1 + quillesAbattuesLancer2;
		}
		return scoreDeCeTour + suivant.scoreCumule();
	}

	Tour getSuivant() {
		return suivant;
	}

	@Override
	public String toString() {
		return "Tour n°" + numero + " (Lancer 1 : " + quillesAbattuesLancer1 + ", Lancer 2 : " + quillesAbattuesLancer2 + ")";
	}
}