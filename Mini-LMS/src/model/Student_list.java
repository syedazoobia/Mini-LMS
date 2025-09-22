package model;

import java.util.ArrayList;
import java.util.Comparator;

public class Student_list {
    private ArrayList<Student> std_list = new ArrayList<>();

    public void add_std(Student... std) {
        for (Student s : std) {
            std_list.add(s);
        }
    }

    public String remove_std(String seat_num) {
        for (int i = 0; i < std_list.size(); i++) {
            if (std_list.get(i).get_seat_num().equals(seat_num)) {
                std_list.remove(i);
                return "Student is successfully removed";
            }
        }
        return "Student not found";
    }

    public Student search_std(String seat_num){
        for(int i=0; i<std_list.size(); i++){
            Student s = std_list.get(i);
            if(std_list.get(i).get_seat_num().equals(seat_num))
            return s;
        }
        return null;
    }

    public Student update_std(String seat_num, String new_name){
        Student s = search_std(seat_num);
        if(s != null){
            s.setname(new_name);
            return s;
        }
        return null;
    }

    public boolean replace_std(String seat_num, Student new_std){
        for(int i=0 ; i <std_list.size(); i++){
            if(std_list.get(i).get_seat_num().equals(seat_num)){
                std_list.set(i,new_std);
                return true;
            }
        }
        return false;
    }

     public void sortByName() {
        std_list.sort(Comparator.comparing(Student::getname));
    }

    public void sortBySeatNum() {
        std_list.sort(Comparator.comparing(Student::get_seat_num));
    }


    @Override
    public String toString() {
        String result = "\n";
        for (Student s : std_list) {
            result += s.toString() + "\n";
        }
        return result;
    }
}
