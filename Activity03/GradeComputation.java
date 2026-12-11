import java.util.Scanner;
public class GradeComputation {
   //method 1 getAverage()
   public static double getAverage(double gr1, double gr2, double gr3)
   {
       double ave = (gr1+gr2+gr3)/3;
       return ave;
   }
   //method 2 getRemarks()
   public static String getRemarks(double ave)
   {
       if (ave>=60){
           return "Passed";
       }
       else{
           return "Failed";
       }
   }
   //method 3 displayResult()
   public static void displayResult(double tempAve)
   {
       double a = tempAve;
       String remarks = getRemarks(a);
       String equiv = getEquiv(a);
       System.out.println("--------------------------");
       System.out.println("Average is: "+a);
       System.out.println("Remark is: "+remarks);
       System.out.println("Equivalent is: "+equiv);
   }
   //method 4 studInfo()
   public static void studentInfo()
   {
       Scanner input = new Scanner(System.in);
       System.out.println("--------------------------");
       System.out.println("Enter Student Number: ");
       String studNum = input.nextLine();
       System.out.println("Enter Course: ");
       String course = input.nextLine();
       System.out.println("Enter Year Level: ");
       String yearLevel = input.nextLine();
       System.out.println("Student Number: "+studNum);
       System.out.println("Course: "+course);
       System.out.println("Year Level: "+yearLevel);
   }
   //method 5 getEquiv()
   public static String getEquiv(double ave)
   {
       if (ave>=90){
           return "A";
       }
       else if (ave>=83){
           return "B";
       }
       else if (ave>=75){
           return "C";
       }
       else if (ave>=60){
           return "D";
       }
       else{
           return "F";
       }
   }
   public static void main(String[] args)
   {
       Scanner input = new Scanner(System.in);
       //Student Information
       studentInfo();
       System.out.println("--------------------------");
       System.out.print("Enter grade 1: ");
       double grade1 = input.nextDouble();
       System.out.print("Enter grade 2: ");
       double grade2 = input.nextDouble();
       System.out.print("Enter grade 3: ");
       double grade3 = input.nextDouble();
       double a = getAverage(grade1,grade2,grade3);
       displayResult(a);
       System.out.println("--------------------------");
   }
}
