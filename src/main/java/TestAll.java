import exception.EmployeeNotFoundException;
import model.Employee;
import service.EmployeeService;

import static  java.lang.IO.println;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class TestAll {
    static void main()
    {
        Scanner sc = new Scanner(System.in);
        EmployeeService service = new EmployeeService();
        List<Employee>emps=new ArrayList<Employee>();
        emps.add(new Employee(100,"A",90));
        emps.add(new Employee(101,"B",null));
        emps.add(new Employee(102,"y",76));
        emps.add(new Employee(103,"t",87));
        emps.add(new Employee(104,"r",45));


        while(true){
            println("\n==========EMPLOYEE TEST SYSTEM======================");
            println("1. SHOW ALL EMPLOYEES");
            println("2. GET Employee SCORE");
            println("3. UPDTAE Employee SCORE");
            println("4. SHOW EMP WITH SCORE > 50%");
            println("5. EXIT");

            println("enter shoice");
            switch (sc.nextInt())
            {
                case 1-> emps.forEach(System.out::println);

                case 2-> {
                    println("enter employee id:");
                    int id = sc.nextInt();
                    try
                    {
                        int score=service.getEmpScoreOrThrow(emps, id);
                        println("score is "+score);
                    }
                    catch (EmployeeNotFoundException e)
                    {
                        println("error "+e.getMessage() );
                    }
                }
                case 3->
                {
                    println("enter employee id:");
                    int id = sc.nextInt();
                    println("enter New Score (-1 for null): ");
                    int score = sc.nextInt();
                    Integer value=(score==-1)?null:score;

                    try
                    {
                        service.updateScore(emps, id, value);
                        println("New Score updated");
                    }
                    catch (EmployeeNotFoundException e)
                    {
                        println("error "+e.getMessage() );
                    }
                }

                case   4->
                {
                    println("Passed employees");
                    service.getPassedEmployees(emps).forEach(System.out::println);
                }

                case 5->
                {
                    println("BYE BYE");
                    System.exit(0);
                }
                default -> println("Invalid input Try Again.....");

            }
        }

    }
}
