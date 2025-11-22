package recordproject;

import exception.EmployeeNotFoundException;


import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

import static java.lang.IO.println;

public class Main {
    static void main()
    {
        Scanner sc = new Scanner(System.in);
        EmpCrud service = new EmpCrud();

        service.addEmployee(new Employee(1,"A",EmployeeRole.DESIGNER,40000));
        service.addEmployee(new Employee(11,"B",EmployeeRole.DEVELOPER,50000));
        service.addEmployee(new Employee(22,"C",EmployeeRole.MANAGER,50000));
        service.addEmployee(new Employee(33,"D",EmployeeRole.TESTER,30000));

/*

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
                    catch (exception.EmployeeNotFoundException e)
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
        */


    }
}
