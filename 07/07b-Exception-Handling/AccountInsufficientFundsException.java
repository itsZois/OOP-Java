//AccountInsufficientFundsException.java
//Create a custom exception

public class AccountInsufficientFundsException extends Exception { //extends the class Exception
    
    private final double shortfall; //unchangeable variable


    //two element constructor, 
    public AccountInsufficientFundsException(String message,double shortfall) {
        super(message); //calls the constructor of the Exception class and stores the message
        this.shortfall = shortfall;
    }

    public double getShortfall() {
        return shortfall;
    }


}
