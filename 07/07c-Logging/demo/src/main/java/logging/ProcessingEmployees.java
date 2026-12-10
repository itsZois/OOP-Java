package logging;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ProcessingEmployees {
    //one logger per class , cant be reasigned
    private static final Logger logger = LogManager.getLogger(ProcessingEmployees.class);

    public static void main(String[] args) {
        List<Employee> employees = Employees.sample();

        logger.info("Employees {} loaded",employees.size());

        for (Employee e: employees) {
            logger.debug("Employee {} stored",e.getName());
            if (e.getSalary() > 7000) 
                logger.warn("High salary: {} ({})",e.getName(),e.getSalary());
        }

    }

}
