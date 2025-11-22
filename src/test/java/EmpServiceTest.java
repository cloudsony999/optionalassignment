import exception.EmployeeNotFoundException;
import model.Employee;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import service.EmployeeService;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

public class EmpServiceTest {

    private List<Employee> emps;
    private EmployeeService service;

    @BeforeEach
    void setUp()
    {

        emps=new ArrayList<Employee>();
        emps.add(new Employee(100,"A",90));
        emps.add(new Employee(101,"B",null));
        emps.add(new Employee(102,"y",76));
        emps.add(new Employee(103,"t",87));
        emps.add(new Employee(104,"r",45));
        service=new EmployeeService();

    }

    @Test
    void getAEmployee()
    {
        assertTrue(service.findEmpById(emps,101).isPresent());
    }


    @Test
    void testScore()
    {
        int sc=service.getEmpScoreOrThrow(emps,104);
        assertEquals(45,sc);
    }

    @Test
    void excep()
    {
        assertThrows(EmployeeNotFoundException.class,()->service.getEmpScoreOrThrow(emps,101));
    }

    @Test
    void update()
    {
        service.updateScore(emps,104,99);
        assertEquals(Optional.of(99),emps.get(4).getTestScore());
    }

    @Test
    void plus50()
    {
        assertEquals(3,service.getPassedEmployees(emps).size());
    }

}
