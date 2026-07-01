import java.time.LocalDate;
public class studentdetails{
    private LocalDate today;
    private int courseid;
    private int studentid;
    private String studentname;
    private String branch;
    private String clgname;
    private String email;
    private long phoneNo;
    private int payfee;
    public studentdetails(LocalDate today,int courseid,int studentid,String studentname,String branch,String clgname,String email,long phoneNo,int payfee){
        this. courseid= courseid;
        this.studentid=studentid;
        this.studentname=studentname;
        this.branch=branch;
        this.clgname=clgname;
        this.email=email;
        this.phoneNo=phoneNo;
        this.payfee=payfee;
        this.today=today;
    }
    public void enrolledstudents(){
        System.out.println("todays date:"+this.today);
        System.out.println("course id:"+courseid);
        System.out.println("Student id:"+studentid);
        System.out.println("Student name:"+studentname);
        System.out.println("branch"+branch);
        System.out.println("collage name"+clgname);
        System.out.println("email id:"+email);
        System.out.println("phone number:"+phoneNo);
        System.out.println("Amount paid:"+payfee);
    }
    public int getpayfee(){
        return payfee;
    }
    public LocalDate gettoday(){
        return today;
    }
}