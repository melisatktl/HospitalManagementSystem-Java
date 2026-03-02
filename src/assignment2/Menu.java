package assignment2;

public enum Menu {

	ADD_DOC(1, "Add a new doctor"),
	ADD_PAT(2, "Add a new patient"),
	ADD_LABTEST(3, "Add a new lab test (catalog)"),
	BOOK_APPOINTMENT(4, "Book an appointment"),
	CANCEL_APP(5, "Cancel an appointment"),
	ORDER_LABTEST(6, "Order a lab test"),
	CANCEL_LABTEST(7, "Cancel a lab test order"),
	DISPLAY(8, "Display all accounts"),
	DIS_FINANCE(9, "Display sorted financial stats"),
	EXIT(0, "Exit");
	
	private final int num;
	private final String description;
	
	Menu(int num, String description) {
		this.num = num;
		this.description = description;
	}

	public int getNum() {
		return num;
	}

	public String getDescription() {
		return description;
	}
	
	public static Menu convertToMenu(int choice) {
		for(Menu m : Menu.values()) {
			if(m.getNum() == choice) {
				return m;
			}
		}
		return null;
	}
	
	public static void printMenu() {
		System.out.println("\nHospital Appointment Management System Menu");
		for(Menu m : Menu.values()) {
			System.out.println(m.getNum() + "." + m.getDescription());
		}
		System.out.println("Enter your choice:");
	}

}
