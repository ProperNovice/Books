package enums;

public enum Credentials {

	DAY_START(1), DAY_END(15), PAGE_START(9), PAGE_END(603), DAY_CURRENT(15);

	private int integer = -1;

	private Credentials(int integer) {
		this.integer = integer;
	}

	public int getInteger() {
		return this.integer;
	}

}
