
// Q4. You are tasked with creating an Employee Payroll Management System in java. Your
// program should allow the user to perform the following tasks through a menu- driven 
// interface:
// 1. Add a new employee: - Create a class Employee with
// - int empID (EmployeeID)
// - string empName (EmployeeName)
// - double empSalary(EmployeeSalary)
// - Include appropriate getterand setter method for  these data members.
// - Ensure that the Employee ID is unique for each employee

// 2. Calculate the gross salary for an employee
// - Create a member function calculate GrossSalary in the employee class 
// - The gross salary should be calculated based on the following rules:
// - If the employee's salary is less than or equal 5000 ,add a 10% bonus
// - If the employee's salary is greater than 5000 but less than or equal to 10000, add a 15% bonus.
// - If the employee's salary is greater than 10000, add a 20% bonus.
// - Display the gross salary

// 3. Display the employee details: 
// - Create a member function displayEmployeeDetails in the Employee class to display
// all the details of an employee (ID, Name, Salary, and Gross Salary).

// 4. Update employee information: 
// - Allow the user to update the employee's name salary using sette method
// 5. Exit the program.

import java.util.*;
public class Employee_payRoll_System {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        ArrayList <Employee> list = new ArrayList();
        Employee e; 

        do{
            System.out.println("\n1.Add a new employee\n2.Calculate the gross salary for an employee\n3.Display the employee details\n4. Update employee information\n5.Exit");
            int ch=sc.nextInt();
            switch(ch)
            {
                case 1:
                    System.out.println("Enter Employee id : ");
                    int id =sc.nextInt();
                    boolean flag=false;
                    for(Object o:list)
                    {
                        Employee emp=(Employee)o;
                        if(id==emp.getEmpID())
                        {
                            flag=true;
                            break;
                        }
                    }
                    if(!flag)
                    {
                        System.out.println("Enter Employee Name :");
                        sc.nextLine();
                        String name=sc.nextLine();
                        System.out.println("Enter Employee Salary :");
                        double salary=sc.nextDouble();
                        e=new Employee(id,name,salary);
                        list.add(e);
                        
                    }
                    else{
                        System.out.println("id is already present try different id ");
                    }
                    break;
                case 2:
                    System.out.println("Enter Employee id : ");
                    id =sc.nextInt();
                    flag=false;
                    for(Object o:list)
                    {
                        Employee emp=(Employee)o;
                        if(id==emp.getEmpID())
                        {   flag=true;
                            emp.grossSalary();
                            break;
                        }
                    }
                    if(!flag)
                    {
                        System.out.println("id not found ");
                    }
                    break;
                    
                case 3:
                    System.out.println("=====================Employee Details ====================");
                    for(Object o:list)
                    {
                        Employee emp=(Employee)o;
                        System.out.println("\nId : "+emp.getEmpID()+"\nName : "+emp.getEmpID());
                        emp.grossSalary();
                    }
                    break;
                    
                case 4:
                    System.out.println("Enter Employee id : ");
                    id =sc.nextInt();
                    flag=false;
                    for(Object o:list)
                    {
                        Employee emp=(Employee)o;
                        if(id==emp.getEmpID())
                        {
                            flag=true;
                            System.out.println("Enter new name :");
                            emp.setEmpName(sc.nextLine());
                            System.out.println("Enter new Salary :");
                            emp.setEmpSalary(sc.nextDouble());
                            
                        }
                    }
                    if(!flag)
                    {
                        System.out.println("Employee not found");                     
                    }
                    break;
                case 5:
                    return;
                default:
                    break;
                }

        }while(true);

    }
}

class Employee {
    int empId;
    String empName;
    double empSalary;

    Employee(){}
    Employee(int empId, String empName, double empSalary){
        this.empId=empId;
        this.empName=empName;
        this.empSalary=empSalary;
    }
    public int getEmpID() 
    {
        return empId;
    }
    public void setEmpID(int empID)
    {
        this.empId = empID;
    }
    public String getEmpName() 
    {
        return empName;
    }
    public void setEmpName(String empName) 
    {
        this.empName = empName;
    }
    public double getEmpSalary() 
    {
        return empSalary;
    }
    public void setEmpSalary(double empSalary) 
    {
        this.empSalary = empSalary;
    }
    void grossSalary()
    {
        if(this.getEmpSalary()>10000)
        {
            System.out.println("total salary : "+this.getEmpSalary());
            System.out.println("Bonuns : "+this.getEmpSalary()/20);
            System.out.println("Gross Salary : "+(this.getEmpSalary()+this.getEmpSalary()/20));
        }
        else if(this.getEmpSalary()>5000)
        {
            System.out.println("total salary : "+this.getEmpSalary());
            System.out.println("Bonuns : "+this.getEmpSalary()/15);
            System.out.println("Gross Salary : "+(this.getEmpSalary()+this.getEmpSalary()/15));
        }
        else
        {
            System.out.println("total salary : "+this.getEmpSalary());
            System.out.println("Bonuns : "+this.getEmpSalary()/10);
            System.out.println("Gross Salary : "+(this.getEmpSalary()+this.getEmpSalary()/10));
        }
    }
}