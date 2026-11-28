//Employee.java
//Employee abstract superclass

public abstract class Employee implements Payable{
    private String firstName;
    private String lastName;
    private String socialSecurityNumber;

    //three-argument constructor
    public Employee(String fname, String lname , String ssn) {
        firstName = fname;
        lastName = lname;
        socialSecurityNumber = ssn;
    }//end three-argument constructor

    //set first name
    public void setFirstName(String fname) {
        firstName = fname;
    }//end method FirstName

    //return firstName
    public String getFirstName() {
        return firstName;
    }//end method getFirstName

    //set last name
    public void setLastName(String lname) {
        lastName = lname;
    }//end method FirstName

    //return lastName
    public String getLastName() {
        return lastName;
    }//end method getLastName

    //set ssn
    public void setSocialSecurityNumber(String ssn) {
        socialSecurityNumber = ssn;
    }//end method setSocialSecurityNumber

    //return ssn
    public String getSocialSecurityNumber() {
        return socialSecurityNumber;
    }//end method getSocialSecurityNumber
    
    //return String presentation of Employee object
    public String toString() {
        return String.format("%s %s\nsocial security number: %S", getFirstName(), getLastName(), getSocialSecurityNumber());
    }//end method toString

    //abstract method overridden by subclasses
    public abstract double earnings(); //no implementation here

    //Note: We do not implement Payable method getPaymentAmount here so this class must be declared Abstract to avoid a compilation error
    
}//end abstract class Employee
