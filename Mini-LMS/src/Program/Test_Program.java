package Program;

import model.*;

public class Test_Program{

    public void run(){

      
        Student_list list = new Student_list();

        // Add some students
        list.add_std(
            new Student("Syeda Zoobia", "CS-01", 1),
            new Student("Amna Imran", "CS-02", 2),
            new Student("Areeba Arshad", "CS-03", 1),
            new Student("Syeda Fazeen", "CS-04", 2),
            new Student("Minsa Khan", "CS-05", 1),
            new Student("Sara Ahmed", "CS-06", 2)
        );

        //Display all students
        System.out.println("Student List:");
        System.out.println(list);
        System.out.println("---------------------------------------------");

        //Search for a student
        System.out.println(list.search_std("CS-01"));
        System.out.println("---------------------------------------------");

        //Update a student's name
        list.update_std("CS-06", "Sara Khan");
        System.out.println("After Name Update:");
        System.out.println(list);
        System.out.println("---------------------------------------------");

        //Remove a student
        list.remove_std("CS-05");
        System.out.println("After Removal:");
        System.out.println(list);
        System.out.println("---------------------------------------------");

        //Sort by name
        list.sortByName();
        System.out.println("After Sorting by Name:");
        System.out.println(list);
        System.out.println("---------------------------------------------");
        
    }
}
