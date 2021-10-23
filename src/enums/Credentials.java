package enums;

public enum Credentials {

	DAY_START(1), DAY_END(31), PAGE_START(1757), PAGE_END(2621), DAY_CURRENT(23);

	private int integer = -1;

	private Credentials(int integer) {
		this.integer = integer;
	}

	public int getInteger() {
		return this.integer;
	}

}
