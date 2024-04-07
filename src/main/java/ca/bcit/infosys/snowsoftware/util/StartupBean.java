package ca.bcit.infosys.snowsoftware.util;

import ca.bcit.infosys.snowsoftware.access.employee.EmployeeEntityManager;
import ca.bcit.infosys.snowsoftware.model.employee.Employee;
import jakarta.annotation.PostConstruct;
import jakarta.ejb.Singleton;
import jakarta.ejb.Startup;
import jakarta.inject.Inject;
import org.mindrot.jbcrypt.BCrypt;

import java.util.List;


@Singleton
@Startup
public class StartupBean {

    private boolean initialized = false;

    /**
     * The employeeEntityManager variable is an instance of the
     * EmployeeEntityManager class.
     * It handles CRUD functionality for the Employee entity.
     */
    @Inject
    private EmployeeEntityManager employeeEntityManager;

//    @PostConstruct
//    public void hashSeedUsersPasswords() {
//        if (!initialized) {
//            List<Employee> employees = employeeEntityManager.getAllEmployees();
//
//            for(Employee emp : employees) {
//                String unhashed = emp.getPassword();
//                String hashed = BCrypt.hashpw(unhashed, BCrypt.gensalt());
//                emp.setPassword(hashed);
//                employeeEntityManager.merge(emp);
//                initialized = true;
//            }
//        }
//    }
}
