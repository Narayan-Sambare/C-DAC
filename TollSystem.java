// Q3. Imagine you are tasked with creating a program to simulate a toll booth. The toll booth keeps
// track of the number of vehicles that have passed through it and the total amount of
// money collected. You need to implement a class TollBooth with appropriate data members
// and member functions to accomplish this.
// here the details of TollBooth class:
//1.dataMemeber:
//totalVehicles: an integer to keep track of the total number of vehicles that have
// passed through the toll booth.
// totalRevenu :A double to store the total revenue collected from tolls.
//2. member function
//1.void reset() reset both the totalVehicles and totalRevenue to zero.
//2.void vehiclePayingToll(int vehicleType, double tollAmount): Accepts an integer
// vehicleType and a double tollAmount. The vehicleType represents the type of car (1
// for standard car, 2 for truck, 3 for bus). The function should increment totalVehicles
// by 1 and add tollAmount to totalRevenue based on the car type.
// 3. int getTotalVehicles() : A getter method that returns the total number of vehicles
// passed through the booth.
// 4.double getTotalRevenue(): A getter method that returns the total revenue collected 
// 3. Menu-drive program 
// write a menu drive program in main() that allows the user to interact with the TollBooth class 
// display the following options:
// 1.add a standard car collect toll
// 2. Add a truck and collect toll
// 3. Add a bus and collect toll
// 4. Display total cars passed
// 5. Display total revenue collected
// 6. Reset booth statistics
// 7. Exit 
// Implement the logic for each menu option using appropriate member functions of the
// TollBooth class. - Continue displaying the menu until the user chooses to exit.
//  Define a fixed toll amount for each type of car (e.g., RS 180 for car ,300 for truck, 350 for bus);

import java.util.Scanner;

public class TollSystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TollBooth t=new TollBooth();
        do {
            System.out.println("\n==========================================\n1.add a car and collect toll\n2.Add a truck and collect toll\n3.Add a bus and collect toll\n4.Display total cars, bus and truck passed\n5.Display total revenue collected\n6.Reset booth statistics\n7.Exit ");
            int ch = sc.nextInt();
            switch (ch) {
                case 1:
                    System.out.println("\ncar added successfully !");
                    t.vehiclePayingToll(1);
                    break;
                case 2:
                    System.out.println("\nTruck added successfully !");
                    t.vehiclePayingToll(2);
                    break;
                case 3:
                    System.out.println("\nBus added successfully !");
                    t.vehiclePayingToll(3);
                    break;
                case 4:
                    System.out.println("\n==========================================\n");
                    System.out.println("Total car passed : "+t.car);
                    System.out.println("Total truck passed : "+t.truck);
                    System.out.println("Total bus passed : "+t.bus);
                    System.out.println("Total Vehicle passed : "+t.totalVehicles);
                    break;
                case 5:
                    System.out.println("\n==========================================\n");
                    System.out.println("Total revenue collected : "+t.totalRevenue);
                    break;
                case 6:
                    System.out.println("\n==========================================");
                    t.reset();
                    System.out.println("The toll both system was reset sucssesfully \n==========================================");
                    break;
                case 7:
                    System.out.println("Program has been shoutDoun \n==========================================\n");
                    return;
                default:
                    break;
            }
        } while (true);
    }
}

class TollBooth {
    static int totalVehicles=0;
    static double totalRevenue=0;
    static int car = 0;// 1
    static int truck = 0;// 2
    static int bus = 0;// 3

    void reset() {
        totalRevenue = 0;
        totalVehicles = 0;
        car=0;
        bus=0;
        truck=0;
    }

    void vehiclePayingToll(int vehicleType) {
        if (vehicleType == 1) {
            totalRevenue += 180;
            car++;
        } else if (vehicleType == 2) {
            totalRevenue += 300;
            truck++;
        } else{
            totalRevenue += 350;
            bus++;
        }
        totalVehicles++;
    }

    int getTotalVehicles()
    {
        return totalVehicles;
    }
    double getTotalRevenue()
    {
        return totalRevenue;

    }
}