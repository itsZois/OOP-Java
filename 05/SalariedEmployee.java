//SalariedEmployee.java
//Salaried Employee class extends Employee

public class SalariedEmployee extends Employee {
    private double weeklySalary;

    //four-argument constructor
    public SalariedEmployee(String fname, String lname, String ssn, double salary) {
        super(fname,lname,ssn);//pass to Employee constructor
        setWeeklySalary(salary);//validate and store salary
    }//end four-argument SalariedEmployee constructor

    //set salary
    public void setWeeklySalary(double salary) {
        weeklySalary = (salary < 0.0) ? 0.0 : salary; 
    }//end method setWeeklySalary

    //return salary
    public double getWeeklySalary() {
        return weeklySalary;
    }//end method getWeeklySalary

    //calculate earnings; override abstract method earnings in Employee
    public double earnings() {
        return weeklySalary;
    }//end method getWeeklySalary

    //calculate earnings: implement interface Payable method that was abstract in superclass
    public double getPaymentAmount() {
        return getWeeklySalary();
    }//end method getPaymentAmount

    //return String representation of SalariedEmployee object
    public String toString() {
        return String.format("salaried employee: %s\n%s: $%,.2f", super.toString(),"weekly salary",getWeeklySalary());
    }//end method toString

}//end class SalariedEmloyee
