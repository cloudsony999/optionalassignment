package recordproject;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class EmpCrud {
    private final List<Employee> emps=new ArrayList<>();

    //create

    public void addEmployee(Employee emp){
        emps.add(emp);
    }
    //read
    public Optional<Employee> getEmployee(int id){
        return emps.stream().filter(e->e.id()==id).findFirst();
    }

    //readbyexception

    public Employee getEmployeeByIdOrThrow(int id){
        return getEmployee(id).orElseThrow(()->new EmployeeNotFoundException("Employee not found "+id));
    }

    //update

    void updateSal(int id,double salary)
    {
        Employee er=getEmployeeByIdOrThrow(id);
        Employee updated=new Employee(
                er.id(), er.name(),er.role(),salary);
        emps.remove(er);
        emps.add(updated);

    }

    //delete

    public void delete(int id)
    {
        Employee er=getEmployeeByIdOrThrow(id);
        emps.remove(er);

    }


    public List<Employee> getEmps()
    {
            return  emps;
    }

}
