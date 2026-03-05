package kp;

import com.kp.ws.Company;
import com.kp.ws.Department;
import com.kp.ws.Employee;
import kp.ws.CompanyServiceClient;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import java.lang.invoke.MethodHandles;
import java.util.List;

/**
 * The SOAP Web Service client application.
 */
@SpringBootApplication
public class ClientApplication {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    /**
     * The primary entry point for launching the application.
     *
     * @param args the command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(ClientApplication.class, args);
    }

    /**
     * Produces the {@link CommandLineRunner}.
     *
     * @param client the {@link CompanyServiceClient}
     * @return the {@link CommandLineRunner}
     */
    @Bean
    CommandLineRunner produceRunner(CompanyServiceClient client) {

        return args -> {
            final Company company = client.getCompany();
            int total = 0;
            for (Department department : company.getDepartments()) {
                total += department.getEmployees().size();
            }
            logger.info("run(): 'getCompany',\n" +
                        "\ttotal number of departments [{}], total number of employees[{}]",
                    company.getDepartments().size(), total);

            final List<Department> departmentsList = client.getDepartments(Constants.DEPARTMENT_NAME);
            logger.info("run(): 'getDepartments',\n" +
                        "\tdepartment name[{}], number of employees[{}]",
                    departmentsList.get(0).getName(), departmentsList.get(0).getEmployees().size());

            final List<Employee> employeesList = client.getEmployees(Constants.DEPARTMENT_NAME,
                    Constants.EMPLOYEE_LAST_NAME);
            logger.info("run(): 'getEmployees',\n" +
                        "\temployee first name[{}], employee last name[{}], employee title[{}]",
                    employeesList.get(0).getFirstName(), employeesList.get(0).getLastName(),
                    employeesList.get(0).getTitle());
        };
    }
}