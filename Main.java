import java.util.*;
public class Main{
    public static void main(String[] args){
        ArrayList<provider> Provider=new ArrayList();
        ArrayList<studentdetails> student=new ArrayList();
        courseprovider pro=new courseprovider();
        details det=new details();
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter User Name::");
        String s=sc.nextLine();
        System.out.println("Enter password");
        String s1=sc.nextLine();
        while(true){
            System.out.println("1>>>couse provider");
            System.out.println("2>>>student");
            System.out.println("3>>>exit");
            System.out.println("Enter your choice");
             int n=sc.nextInt();
        switch(n){
            case 1:
               // System.out.println("1>>>course provider");
                int t;
                do{
                System.out.println("1>>>Add couses");
                System.out.println("2>>>view all courses");
                System.out.println("3>>>update courses");
                System.out.println("4>>>Search course");
                System.out.println("5>>>delete couses");
                System.out.println("6>>>view enrolled students");
                System.out.println("7>>>view registered students");
                System.out.println("8>>>back");

                System.out.println("enter any option");
                 t=sc.nextInt();
                switch(t){
                    case 1:
                        System.out.println("1>>>Add couses");
                        pro.addcour(Provider, sc);
                        break;
                    case 2:
                        System.out.println("2>>>view all couses");
                        pro.viewallcouses(Provider);

                        break;
                    case 3:
                        System.out.println("3>>>update courses");
                        pro.updatecourses(Provider, sc);
                        break;
                    case 4:
                        System.out.println("4>>>Search course by id");
                        pro.search(Provider, sc);
                        break;
                    case 5:
                        System.out.println("5>>>delete courses");
                        pro.deletecourse(Provider, sc);
                        break;
                    case 6:
                        System.out.println("6>>>view enrolled students");
                        det.enrollcourse(Provider,student, sc);
                        break;
                    case 7:
                        System.out.println("7>>>view registered students");
                        det.registeredstudents(student);
                        break;
                    case 8:
                       System.out.println("8>>>back");
                       break;    
                    default:
                        System.out.println("Enter valid option");   
                        break;                     
                }
                }
                while(t!=8);
                break;
            case 2:
                int choice;
                do{
                System.out.println("1>>>view all course");
                System.out.println("2>>>Search course by id");
                System.out.println("3>>>view enrolled couses");
                System.out.println("4>>>view registerd courses");
                System.out.println("5>>>view completed courses");
                System.out.println("6>>>back");
                System.out.println("Enter your choice");
                choice=sc.nextInt();
                switch(choice){
                    case 1:
                        int option;
                        do { 
                            System.out.println("1>>>view all couses");
                            System.out.println("2>>>Enroll courses");
                            System.out.println("3>>>back");
                            System.out.println("enter an option");
                            option=sc.nextInt();
                            switch(option){
                                case 1:
                                     System.out.println("1>>>view all courses");
                                    pro.viewallcouses(Provider);
                                    break;
                                case 2:
                                    System.out.println("Enroll courses");
                                    det.enrollcourse(Provider,student, sc); 
                                case 3:
                                    System.out.println("3>>>back");
                                    break;
                                default:
                                    System.out.println("enter valid option");         

                            }
                            
                        } while (option!=3);
                        
                        break;
                    case 2:
                        int opt;
                        do { 
                            System.out.println("1>>>Search by course id");
                            System.out.println("2>>>Enroll the course");
                            System.out.println("3>>>back");
                            System.out.println("Enter  an option");
                            opt=sc.nextInt();
                            switch(opt){
                                case 1:
                                    System.out.println("1>>>Search couse by id");
                                    pro.search(Provider, sc);
                                    break;
                                case 2:
                                    System.out.println("2>>>Enroll course");
                                    det.enrollcourse(Provider,student, sc); 
                                    break; 
                                case 3:
                                    System.out.println("3>>>back") ;
                                    break;
                                default:
                                    System.out.println("Enter valid option");
                                    break;       
                            }
                            
                        } while (opt!=3);
                        
                        break;
                    case 3:
                        System.out.println("3>>>view enrolled courses");
                        det.viewenrolled(student);
                    case 4:
                        System.out.println("4>>>view registered courses");
                        det.registeredstudents(student);
                        break;
                    case 5:
                        System.out.println("5>>>view completed courses");
                        break;
                    case 6:
                        System.out.println("6>>>back");
                        break;
                    default:
                        System.out.println("enter valid option"); 
                        break;                       
                }
                }
                while(choice!=6);
                break;
            case 3:
                System.out.println("Thankyou for visiting");
                return;
            default:
                System.out.println("Enter valid option");
                break;
                }
                
        }
        
        }
        
    }