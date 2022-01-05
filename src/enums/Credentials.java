package enums;

public enum Credentials {

	DAY_START(1), DAY_END(31), PAGE_START(9), PAGE_END(654), DAY_CURRENT(5);

	private int integer = -1;

	private Credentials(int integer) {
		this.integer = integer;
	}

	public int getInteger() {
		return this.integer;
	}

}
