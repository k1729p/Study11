package kp.ws;

import com.kp.ws.*;
import kp.Constants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

import java.lang.invoke.MethodHandles;
import java.util.List;

/**
 * The {@link Company} service client.
 */
public class CompanyServiceClient extends WebServiceGatewaySupport {
    private static final Logger slf4jLogger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    /**
     * Gets the {@link Company} with all {@link Department}s and {@link Employee}s.
     *
     * @return the {@link Company}
     */
    public Company getCompany() {

        final GetCompanyRequest request = new GetCompanyRequest();

        final GetCompanyResponse response = (GetCompanyResponse) getWebServiceTemplate()
                .marshalSendAndReceive(Constants.ENDPOINT_ADDRESS, request, Constants.COMPANY_REQUEST_CALLBACK);
        final Company company = response.getCompany();
        slf4jLogger.info("getCompany():");
        return company;
    }

    /**
     * Gets the {@link Department}s with given {@link Department}'s name.
     *
     * @param departmentName the {@link Department}'s name
     * @return the list of {@link Department}s
     */
    public List<Department> getDepartments(String departmentName) {

        final GetDepartmentsRequest request = new GetDepartmentsRequest();
        request.setDepartmentName(departmentName);

        final GetDepartmentsResponse response = (GetDepartmentsResponse) getWebServiceTemplate()
                .marshalSendAndReceive(Constants.ENDPOINT_ADDRESS, request, Constants.DEPARTMENTS_REQUEST_CALLBACK);
        final List<Department> departmentsList = response.getDepartments();
        slf4jLogger.info("getDepartments():\n\tdepartment name[{}], departments list size[{}]",
                departmentName, departmentsList.size());
        return departmentsList;
    }

    /**
     * Gets the {@link Employee}s with given {@link Department}'s name and {@link Employee}'s last name.
     *
     * @param departmentName   the {@link Department}'s name
     * @param employeeLastName the {@link Employee}'s last name
     * @return the list of {@link Employee}s
     */
    public List<Employee> getEmployees(String departmentName, String employeeLastName) {

        final GetEmployeesRequest request = new GetEmployeesRequest();
        request.setDepartmentName(departmentName);
        request.setEmployeeLastName(employeeLastName);

        final GetEmployeesResponse response = (GetEmployeesResponse) getWebServiceTemplate()
                .marshalSendAndReceive(Constants.ENDPOINT_ADDRESS, request, Constants.EMPLOYEE_REQUEST_CALLBACK);
        final List<Employee> employeesList = response.getEmployees();
        slf4jLogger.info("getEmployees():\n\t department name[{}], employee last name[{}], employees list size[{}]",
                departmentName, employeeLastName, employeesList.size());
        return employeesList;
    }
}