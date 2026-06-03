package com.array;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
Find maximum average grade. Given a list of student test scores, find the best average grade. Each student may have more than one test score. Examples -
Input = [ [ "Bobby", 87], [ "Charles", 100], [ "Eric", 64], [ "Charles", 22]], Output: 87 (Charles (100+22)/2)
Input = [ [ "Bill", 90], [ "Paul", 50], [ "Will", 78], [ "Jack", 82]], Output: 90 (Bill)
 */
public class MaxAverage {
    public static void main(String[] args) {
        List<Student> scores=List.of(new Student("Bill", 90),new Student("Paul", 50), new Student("Eric", 64
        ),new Student("Will", 78),new Student("Jack",82));
        for(Student std:scores){
            System.out.println(std.getName()+" "+std.getMarks());
        }
        System.out.println("Maximum Average-> " + maxAverage(scores));

    }

    private static int maxAverage(List<Student> scores) {
        int maxAvg= 0;
        HashMap<String,Integer> map = new HashMap<>();
        for(Student student:scores){
            if(map.containsKey(student.getName())){
                map.put(student.getName(),(map.getOrDefault(student.getName(),0)+student.getMarks())/2);
            } else{
                map.put(student.getName(),student.getMarks());
            }
        }
        for(Map.Entry<String,Integer> entry: map.entrySet()){
            System.out.println(entry.getKey() +"->"+entry.getValue());
            int avg = entry.getValue();
            maxAvg = Math.max(maxAvg,avg);
        }
        return  maxAvg;
    }

    static class Student{
        String name;
        int marks;

        public Student(String name,int marks){
            this.name = name;
            this.marks = marks;
        }
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public int getMarks() {
            return marks;
        }

        public void setMarks(int marks) {
            this.marks = marks;
        }
    }
}
