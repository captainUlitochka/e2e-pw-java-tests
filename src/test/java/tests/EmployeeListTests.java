package tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.Test;
//import pages.EmployeePage;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class EmployeeListTests extends BaseTest {

    @Test
    @Description("Новый сотрудник добавляется")
    void shouldAddNewEmployee() {
        /*
        String employeeName = RandomDataGenerator.employeeName();

        EmployeePage employeePage = openMainPage(USER_ADMIN)
                .getNavigationMenu()
                .goToEmployees()
                .createEmployee(employeeName);
        String employeeNameFromPage = employeePage
                .findEmployeeByName(employeeName)
                .getEmployeeName();

        assertEquals(employeeName, employeeNameFromPage);

         */
    }
}
