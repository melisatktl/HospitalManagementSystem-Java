package assignment2;

public enum DoctorType {
	
	GENERAL_PRACTITIONER(1, "General Practitioner"),
    SURGEON(2, "Surgeon"),
    SPECIALIST(3, "Specialist");

    private int value;
    private String type;

    DoctorType(int value, String type) {
        this.value = value;
        this.type = type;
    }

    public int getValue() { 
    	return value;
    }
    
    public String getType() { 
    	return type;
    }

    public static DoctorType fromInt(int val) {
        for (DoctorType d : DoctorType.values()) {
            if (d.value == val) {
            	return d;
            }
        }
        return null;
    }
    
    public static void printType() {
		System.out.println("\nPlease enter the type of doctor you would like to create:");
		for(DoctorType d : DoctorType.values()) {
			System.out.println(d.getValue() + "." + d.getType());
		}
	}

}
