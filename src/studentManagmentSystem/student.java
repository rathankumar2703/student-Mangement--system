package studentManagmentSystem;
import java.util.*;

class studentDetails {
     private int rollno;
     private String name;
     private String branch;
     public String schoolname;

     studentDetails(int rollno, String name, String branch, String schoolname) {
         this.rollno = rollno;
         this.name = name;
         this.branch = branch;
         this.schoolname = schoolname;

     }
     studentDetails(){}


     public int getRollno(){
         return rollno;
     }
     public String getName(){
         return name;
     }
     public String getBranch(){
         return branch;

     }
     public String getSchoolname(){
         return schoolname;
     }
     public int setRollno() {
        return  this.rollno = rollno;
     }
    public String setName() {
        return  this.name = name;
    }
    public String setBranch() {
        return  this.branch = branch;
    }
    public String setSchoolName() {
        return  this.schoolname= schoolname;
    }
@Override
    public String toString (){
         return rollno +" "+name+" "+branch+"" +schoolname;
    }

     }



public class student {
    private static Scanner sc=new Scanner(System.in);
    private static ArrayList student=new ArrayList();
    public static void main(String []args){
        Scanner sc=new Scanner (System.in);
        boolean run=true;
        while(run){
            printmenu();
            int choice=sc.nextInt();
            switch (choice){
                case 1->addstudent();
                case 2->viewstudnt();
                case 3->{System.out.println("Exiting the loop ");
                    run=false;}
                default -> System.out.println("select the valid option");

            }
        }
        studentDetails st=new studentDetails(191,"rathan","cse","MGIT");

        System.out.println(st);

    }
    public static void printmenu(){
        System.out.println("Student management system ");
        System.out.println("1. add student " +
                "2.view student"+
        "3.Exit");
    }
    public static void addstudent(){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter student rollno");
       int rollno=sc.nextInt();
       sc.nextLine();
       System.out.println("enter student name");
       String name=sc.nextLine();
       System.out.println(" ");
       System.out.println("enter the student branch");
       String branch=sc.nextLine();
       System.out.println("enter the college name");
       String schoolname=sc.nextLine();;
       studentDetails std=new studentDetails(rollno,name,branch,schoolname);
       student.add(std);;
    }
    public static void viewstudnt(){
        System.out.println(student);
    }


}
