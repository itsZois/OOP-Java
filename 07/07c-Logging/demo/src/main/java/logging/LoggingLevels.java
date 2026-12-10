package logging;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class LoggingLevels {
    private static final Logger logger = LogManager.getLogger(LoggingLevels.class);

    public static void main(String[] args) {
        logger.trace("Είσοδος στη main");
        logger.debug("Λεπτομέρειες για αποσφαλμάτωση");
        logger.info("Η εφαρμογή ξεκίνησε");
        logger.warn("Κάτι ασυνήθιστο");
        logger.error("Κάτι πήγε στραβά");
        logger.fatal("Η εφαρμογή τερματίζει");

        try {
            int x = 10 / 0;
        } catch (ArithmeticException e) {
            logger.error("Αποτυχία υπολογισμού", e);   // η εξαίρεση τελευταία: γράφεται και το stack trace
        }
    }
}
