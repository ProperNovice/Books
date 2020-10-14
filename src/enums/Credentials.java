package enums;

public enum Credentials {

	DAY_START(16), DAY_END(31), PAGE_START(1), PAGE_END(460), DAY_CURRENT(31);

	private int integer = -1;

	private Credentials(int integer) {
		this.integer = integer;
	}

	public int getInteger() {
		return this.integer;
	}

}
