package main;

import enums.Credentials;
import utils.Logger;

public class Books {

	private int totalDays, totalPages, dayCurrent, upToDatePage;
	private double pagesPerDay;

	public Books() {

		totalDays();
		totalPages();
		pagesPerDay();
		dayCurrent();
		upToDatePage();

		print();

	}

	private void totalDays() {

		int dateStart = Credentials.DAY_START.getInteger();
		int dateEnd = Credentials.DAY_END.getInteger();

		this.totalDays = dateEnd - dateStart + 1;

	}

	private void totalPages() {

		int pageStart = Credentials.PAGE_START.getInteger();
		int pageEnd = Credentials.PAGE_END.getInteger();

		this.totalPages = pageEnd - pageStart + 1;

	}

	private void pagesPerDay() {

		this.pagesPerDay = (double) this.totalPages / this.totalDays;
		this.pagesPerDay *= 10;

		int pagesPerDayInt = (int) Math.ceil(this.pagesPerDay);
		this.pagesPerDay = (double) pagesPerDayInt;
		this.pagesPerDay /= 10;

	}

	private void dayCurrent() {
		this.dayCurrent = Credentials.DAY_CURRENT.getInteger() - Credentials.DAY_START.getInteger()
				+ 1;
	}

	private void upToDatePage() {

		double upToDatePageDouble = Math.ceil(this.pagesPerDay * this.dayCurrent);

		this.upToDatePage = (int) upToDatePageDouble;

		this.upToDatePage += Credentials.PAGE_START.getInteger();
		this.upToDatePage--;
		this.upToDatePage = Math.min(this.upToDatePage, Credentials.PAGE_END.getInteger());

	}

	private void print() {

		Logger.log("total pages - " + this.totalPages);
		Logger.log("pages per day - " + this.pagesPerDay);
		Logger.newLine();
		Logger.log("current day - " + this.dayCurrent + "/" + this.totalDays);
		Logger.log("up to date page read - " + this.upToDatePage);

	}

	public static void main(String[] args) {
		Logger.startLogging();
		new Books();
	}

}
