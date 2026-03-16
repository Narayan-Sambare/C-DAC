// Q1. Create a class called Student with the following private data members:
// 1. name (string)
// 2. rollNumber(int)
// 3. marks(float)
// 4. grade(char)
// Implement getter and setter 
// Create a member function calculateGrade() that calculates the grade based on the followinggrading scale:
// A: 90-100
// B: 80-89
// C: 70-79
// D: 60-69
// F: Below 60
// Implement a menu-driven program
// 1. Accept Information
// 2. Display information
// 3. Calculate Grade
// 4. Exit the program. 

import java.util.*;

public class calculateGrade {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> list = new ArrayList<>();
        do{
            System.out.println("\n========================================1\n1. Accept Information\n2. Display information\n3. Calculate Grade\n4. Exit the program.");
        int ch = sc.nextInt();
        switch (ch) {
            case 1:
                System.out.println("==============Enter student Information=============");
                sc.nextLine();
                System.out.println("Enter Name: ");
                String name = sc.nextLine();
                System.out.println("Enter RollNumber: ");
                int rollNumber = sc.nextInt();
                System.out.println("Enter mark: ");
                float mark = sc.nextFloat();
                Student s = new Student(name, rollNumber, mark);
                list.add(s);
                break;
            case 2:
                System.out.println("==============Student Information=============");
                for (Object obj : list) {
                    Student st = (Student) obj;
                    System.out.println("Name : " + st.getName() + "\tRollNumber : " + st.getRollNumber() + "\tmark : "
                            + st.getMark() + "\tGrade : " + st.getGrade());
                }
                break;
            case 3:
                System.out.println("Enter student RollNumber");
                int roll = sc.nextInt();
                for (Object obj : list) {
                    Student st = (Student) obj;
                    char grade = st.calculateGrade(roll);
                    if(st.getRollNumber()==roll && grade>='A')
                    {
                    System.out.println("Grade is "+grade);
                    System.out.println("==================================\nstudent Name : " + st.getName() + "\tRollNumber : " + st.getRollNumber() + "\tmark : "
                            + st.getMark() + "\tGrade : " + st.getGrade());
                            break;
                    }
                }
                break;
            case 4:
                return;
            default:
                break;
        }
        }while(true);
    }
}

class Student {
    private String name;
    private int rollNumber;
    private float mark;
    private char grade;

    Student() {

    }

    Student(String name, int rollNumber, float mark) {
        this.name = name;
        this.mark = mark;
        this.rollNumber = rollNumber;
    }

    public String getName() {
        return name;
    }

    public void setName(String n) {
        this.name = name;
    }

    public int getRollNumber() {
        return rollNumber;
    }

    public void setRollNumbar(int n) {
        this.rollNumber = n;
    }

    public float getMark() {
        return mark;
    }

    public void setMark(float n) {
        this.mark = n;
    }

    public char getGrade() {
        return grade;
    }

    public void setGrade(char n) {
        this.grade = n;
    }

    char calculateGrade(int roll) {
        if (this.getRollNumber() == roll) {
            if (this.getMark() >= 90) {
                this.setGrade('A');
            } else if (this.getMark() >= 80) {
                this.setGrade('B');
            } else if (this.getMark() >= 70) {
                this.setGrade('C');
            } else if (this.getMark() >= 60) {
                this.setGrade('D');
            } else {
                this.setGrade('F');
            }
        }
        return this.getGrade();
    }
}