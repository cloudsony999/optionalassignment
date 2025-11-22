package service;

import exception.EmployeeNotFoundException;
import model.Employee;

import java.util.List;
import java.util.Optional;

public class EmployeeService {

    //safe getter method using filter + Optional

    public Optional<Employee> findEmpById(List<Employee> employeeList,int id)
    {

        return employeeList
                .stream()
                .filter(r->r.getId()==id)
                .findFirst();//returns Optional<Employee>
    }

    //Getting employee score using orElseThrow()

public int getEmpScoreOrThrow(List<Employee> employeeList,int id)
{
   Employee emp= findEmpById(employeeList,id).orElseThrow(()->new EmployeeNotFoundException("Employee not found with id "+id));
   //score may be also null
    return emp.getTestScore().orElseThrow(()->new EmployeeNotFoundException("Employee score missing for employee with id "+id));
}

//update score safely using map()

    public void updateScore(List<Employee> employeeList,int id,Integer newScore)
    {
        findEmpById(employeeList,id)
                .ifPresentOrElse(
                        e->e.setTestScore(newScore),
                        ()->{throw new EmployeeNotFoundException("cant update Employee missing with id "+id);}
                );
    }

    //Only emp with score > 50

    public List<Employee> getPassedEmployees(List<Employee> employeeList)
    {
        return employeeList.stream()
                .filter((e->e.getTestScore().orElse(0)>50)).toList();
    }

}
