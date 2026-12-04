package model;

public enum RidingStyle {
	FREESTYLE(-2), ALL_MOUNTAIN(0), FREERIDE(+2), POWDER(+4);

	private final int ajustementCm;

	RidingStyle(int ajustementCm) {
		this.ajustementCm = ajustementCm;
	}

	public int ajustementCm() {
		return ajustementCm;
	}
}
