import java.time.LocalDate;

public class provider{
    private int id;
    private String Coursename;
    private String Trainername;
    private int fee;
    private String startingdate;
    private String Endingdate;
    private LocalDate deadline;
    public provider(int id,String Coursename,String Trainername,int fee,String startingdate,String Endingdate,LocalDate deadline){
        this.id=id;
        this.Coursename=Coursename;
        this.Trainername=Trainername;
        this.fee=fee;
        this.startingdate=startingdate;
        this.Endingdate=Endingdate;
        this.deadline=deadline;
    }
    public void viewcourses(){
        System.out.println("course id:"+id);
        System.out.println("coursename:"+Coursename);
        System.out.println("Trainername:"+Trainername);
        System.out.println("fee:"+fee);
        System.out.println("Startin date:"+startingdate);
        System.out.println("Ending date:"+Endingdate);
        System.out.println("deadline:"+deadline);
    }
    public int getid(){
        return id;
    }
    public LocalDate getdeadline(){
        return deadline;
    }
    public void setCoursename(String Coursename){
        this.Coursename=Coursename;
    }
    public void setTrainername(String Trainername){
        this.Trainername=Trainername;
    }
    public void setfee(int fee){
        this.fee= fee;
    }
    public void setstartingdate(String startingdate){
        this.startingdate= startingdate;
    }
    public void setEndingdate(String Endingdate){
        this.Endingdate= Endingdate;
    }
    public void setdeadline(LocalDate deadline){
        this.deadline= deadline;
    }

}