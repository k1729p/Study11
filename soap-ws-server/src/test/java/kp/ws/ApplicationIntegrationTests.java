package kp.ws;

import com.kp.ws.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.boot.test.web.server.LocalServerPort;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.util.ClassUtils;
import org.springframework.ws.client.core.WebServiceTemplate;

import java.lang.invoke.MethodHandles;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertEquals;

/**
 * The integration tests with the {@link WebServiceTemplate}.
 */
@ExtendWith(SpringExtension.class)
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
class ApplicationIntegrationTests {
    private static final Logger logger = LoggerFactory.getLogger(MethodHandles.lookup().lookupClass());

    private final Jaxb2Marshaller marshaller = new Jaxb2Marshaller();

    private final WebServiceTemplate webServiceTemplate = new WebServiceTemplate(marshaller);

    @LocalServerPort
    private int port = 0;

    private String requestUri;
    private static final String DEPARTMENT_NAME = "N-a-m-e-01";
    private static final String EMPLOYEE_LAST_NAME = "L-N-a-m-e-01";

    /**
     * Initializes the {@link Jaxb2Marshaller}.
     *
     * @throws Exception the {@link Exception}.
     */
    @BeforeEach
    void init() throws Exception {

        marshaller.setPackagesToScan(ClassUtils.getPackageName(GetCompanyRequest.class));
        marshaller.afterPropertiesSet();
        requestUri = String.format("http://localhost:%s/ws", port);
    }

    /**
     * Should get the company.
     */
    @Test
    void shouldGetCompany() {
        // GIVEN
        final GetCompanyRequest request = new GetCompanyRequest();
        // WHEN
        final GetCompanyResponse response = (GetCompanyResponse) webServiceTemplate.marshalSendAndReceive(requestUri,
                request);
        // THEN
        assertThat(response).isNotNull();
        assertThat(response.getCompany()).isNotNull();
        assertEquals(2, response.getCompany().getDepartments().size());
        logger.info("shouldGetCompany():");
    }

    /**
     * Should get the departments.
     */
    @Test
    void shouldGetDepartments() {
        // GIVEN
        final GetDepartmentsRequest request = new GetDepartmentsRequest();
        request.setDepartmentName(DEPARTMENT_NAME);
        // WHEN
        final GetDepartmentsResponse response = (GetDepartmentsResponse) webServiceTemplate
                .marshalSendAndReceive(requestUri, request);
        // THEN
        assertThat(response).isNotNull();
        assertThat(response.getDepartments()).isNotNull();
        assertEquals(1, response.getDepartments().size());
        assertEquals(DEPARTMENT_NAME, response.getDepartments().get(0).getName());
        logger.info("shouldGetDepartments():");
    }

    /**
     * Should get the employees.
     */
    @Test
    void shouldGetEmployees() {
        // GIVEN
        final GetEmployeesRequest request = new GetEmployeesRequest();
        request.setDepartmentName(DEPARTMENT_NAME);
        request.setEmployeeLastName(EMPLOYEE_LAST_NAME);
        // WHEN
        final GetEmployeesResponse response = (GetEmployeesResponse) webServiceTemplate
                .marshalSendAndReceive(requestUri, request);
        // THEN
        assertThat(response).isNotNull();
        assertThat(response.getEmployees()).isNotNull();
        assertEquals(1, response.getEmployees().size());
        assertEquals(EMPLOYEE_LAST_NAME, response.getEmployees().get(0).getLastName());
        logger.info("shouldGetEmployees():");
    }
}