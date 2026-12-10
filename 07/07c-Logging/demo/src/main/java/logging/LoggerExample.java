package logging;

import java.util.logging.Level;
import java.util.logging.Logger;

public class LoggerExample {
    //one logger per class,not per instanse and cant be reasigned
    private static final Logger LOGGER = Logger.getLogger(LoggerExample.class.getName());
    //Logger.getLogger() returns the logger registered thner that name , or creates it if it doesnt exits
    //LoggerExample.class.getName() uses the fully qualified name (logging.LoggerExample)
     public static void main(String[] args) {
        LOGGER.info("Application Started");
        LOGGER.log(Level.WARNING, "Low balance: {0}",12.5);
        LOGGER.fine("Does not appear: Default level is INFO");

     }

}
