package bowling;


class DernierTour extends Tour {

	private int quillesTroisiemeLancer = 0;


	DernierTour() {
		this.numero = 10;
		this.suivant = null;
	}

	@Override
	void enregistreLancer(int quillesAbattues) {
		if (quillesAbattues < 0) {
			throw new IllegalArgumentException("Le nombre de quilles ne peut pas être négatif");
		}

		boulesLancees++;
		switch (boulesLancees) {
			case 1:
				quillesAbattuesLancer1 = quillesAbattues;
				break;
			case 2:
				quillesAbattuesLancer2 = quillesAbattues;
				break;
			case 3:
				quillesTroisiemeLancer = quillesAbattues;
				break;
			default:
				throw new IllegalStateException("Impossible d'effectuer plus de trois lancers au dernier tour");
		}
	}

	@Override
	int bonusPourStrike() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2;
	}

	@Override
	int scoreCumule() {
		return quillesAbattuesLancer1 + quillesAbattuesLancer2 + quillesTroisiemeLancer;
	}

	@Override
	public boolean estTermine() {
		return (estUnStrike() || estUnSpare()) ? (boulesLancees == 3) : (boulesLancees == 2);
	}

	@Override
	public String toString() {
		return super.toString() + ", Lancer 3 : " + quillesTroisiemeLancer;
	}
}