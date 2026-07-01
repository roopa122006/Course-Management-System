import java.time.LocalDate;
import java.util.*;
public class details {
    public void enrollcourse(ArrayList<provider> Provider,ArrayList<studentdetails>student,Scanner sc){
        for(provider p:Provider){

        LocalDate deadline = p.getdeadline();
        LocalDate today = LocalDate.now();

if(today.isAfter(deadline)) {
    System.out.println("Course registration deadline over");
} else {
    System.out.println("Enrollment Allowed");

        System.out.println("Enter course id:");
        int courseid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter student id:");
        int studentid=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter student name:");
        String studentname=sc.nextLine();
        System.out.println("Enter branch");
        String branch=sc.nextLine();
        System.out.println("Enter collage name");
        String clgname=sc.nextLine();
        System.out.println("Enter email");
        String emial=sc.nextLine();
        System.out.println("Enter phone number");
        long phoneNo=sc.nextLong();
        System.out.println("pay fee");
        int payfee=sc.nextInt();
        student.add(new studentdetails(today,courseid,studentid,studentname,branch,clgname,emial,phoneNo,payfee));

    }
        }
    }
    
    public void viewenrolled(ArrayList<studentdetails> student){
        if(student.isEmpty()){
            System.out.println("not enrolled yet");
        }
        for(studentdetails l:student){
            l.enrolledstudents();
        }
    }
    public void registeredstudents(ArrayList<studentdetails> student){
        for(studentdetails a:student){
        if(a.getpayfee()<=0){
            System.out.println("you enrolled the course>>>>NOT REGISTERED YET");

        }
       else{
            
            a.enrolledstudents();
        }

    }

    }
    public void registeredstudentscount(ArrayList<studentdetails> student){
        int count=0;
        for(studentdetails a:student){
        if(a.getpayfee()>0){
            a.enrolledstudents();
            count++;
        }
    }
            System.out.println("-----------------------");
            System.out.println("number of register student:"+count);

        }
}