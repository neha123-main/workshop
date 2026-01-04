package WEEK9WORKSHOP;

class Staff extends Person {
    int workingHours;
    double ratePerHour;

   
    Staff(int id, String name, int workingHours, double ratePerHour) {
        super(id, name, 0); // basicSalary not needed for staff
        this.workingHours = workingHours;
        this.ratePerHour = ratePerHour;
    }

    
    double calculateSalary() {
        return workingHours * ratePerHour;
    }
}


