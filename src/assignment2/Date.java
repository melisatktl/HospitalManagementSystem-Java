package assignment2;

public class Date {
	
	private int day;
	private int month;
	private int year;
	
	public Date(int theDay, int theMonth, int theYear) throws NotValidDateException{
		month = checkMonth(theMonth);
		year = theYear;
		day = checkDay(theDay);
	}
	
	private int checkDay(int testDay) throws NotValidDateException{
		int[] daysPerMonth = {0, 31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
		if(testDay > 0 && testDay <= daysPerMonth[month]) {
			return testDay;
		}
		if(month == 2 && testDay == 29 && (year % 400 == 0 || (year % 4 == 0 && year % 100 != 0))) {
			return testDay;
		}
		
		throw new NotValidDateException("Invalid date: " + testDay + "/" + month + "/" + year);
	}
	
	private int checkMonth(int testMonth) throws NotValidDateException{
		if (testMonth > 0 && testMonth <= 12) {
			return testMonth;
		}else {
			throw new NotValidDateException("Invalid month: " + testMonth);
		}
	}
	
	public String toString() {
		return String.format("%d/%d/%d", day, month, year);
	}
	

}
