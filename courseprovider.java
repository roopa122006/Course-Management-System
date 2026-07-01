import java.time.LocalDate;
import java.util.*;
public class courseprovider{
    public void addcour(ArrayList<provider> Provider,Scanner sc){
        System.out.println("Enter course id");
        int id=sc.nextInt();
        sc.nextLine();
        System.out.println("Enter course name");
        String Coursename=sc.nextLine();
        System.out.println("Enter Trainer name");
        String Trainername=sc.nextLine();
        System.out.println("Enter course fee");
        int fee=sc.nextInt();
        sc.nextLine();
        System.out.println("Starting date");
        String startingdate=sc.nextLine();
        System.out.println("Ending date");
        String Endingdate=sc.nextLine();
        System.out.println("Enter deadline (yyyy-mm-dd):");
        LocalDate deadline = LocalDate.parse(sc.next());
        Provider.add(new provider(id,Coursename,Trainername,fee,startingdate,Endingdate,deadline));


    }
    public void viewallcouses(ArrayList<provider> Provider){
        if(Provider.isEmpty()){
            System.out.println("No courses are available");
        }
        for(provider p:Provider){
            p.viewcourses();

        }

    }
  public void updatecourses(ArrayList<provider> Provider, Scanner sc) {

    System.out.println("Enter Course ID:");
    int id = sc.nextInt();

    for(provider p : Provider) {

        if(p.getid() == id) {

            int choice;

            do {
                System.out.println("1. Course Name");
                System.out.println("2. Trainer Name");
                System.out.println("3. Fee");
                System.out.println("4. Starting Date");
                System.out.println("5. Ending Date");
                System.out.println("6. Deadline");
                System.out.println("7. Finish");

                System.out.println("Enter Choice:");
                choice = sc.nextInt();
                sc.nextLine();

                switch(choice) {

                    case 1:
                        System.out.println("Enter New Course Name:");
                        p.setCoursename(sc.nextLine());
                        break;

                    case 2:
                        System.out.println("Enter New Trainer Name:");
                        p.setTrainername(sc.nextLine());
                        break;

                    case 3:
                        System.out.println("Enter New Fee:");
                        p.setfee(sc.nextInt());
                        break;

                    case 4:
                        System.out.println("Enter New Starting Date:");
                        p.setstartingdate(sc.nextLine());
                        break;

                    case 5:
                        System.out.println("Enter New Ending Date:");
                        p.setEndingdate(sc.nextLine());
                        break;

                    case 6:
                        System.out.println("Enter New Deadline:");
                        p.setdeadline(LocalDate.parse(sc.next()));
                        break;

                    case 7:
                        System.out.println("Update Completed");
                        break;

                    default:
                        System.out.println("Invalid Choice");
                }

            } while(choice != 7);

            return;
        }
    }

    System.out.println("Course ID Not Found");
}
public void search(ArrayList<provider>Provider,Scanner sc){
    int searchid;
    System.out.println("Enter course id");
    searchid=sc.nextInt();
    boolean found=false;
    for(provider d:Provider){
        if(searchid == d.getid()){
            d.viewcourses();
            found=true;
            break;

        }
    }
    if(!found) {
        System.out.println("Course ID Not Found");

    }
}
public void deletecourse(ArrayList<provider> Provider, Scanner sc) {

    System.out.println("Enter Course ID to Delete:");
    int id = sc.nextInt();

    for(int i = 0; i < Provider.size(); i++) {

        if(Provider.get(i).getid() == id) {

            Provider.remove(i);

            System.out.println("Entire Course Deleted Successfully");
            return;
        }
    }

    System.out.println("Course ID Not Found");
}
}