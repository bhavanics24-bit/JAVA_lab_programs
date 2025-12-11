import java.util.Scanner;

public class Student{
    String USN;
    String name;
    int n;
    int[] credits;
    int[] marks;

    void accept(){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter USN:");
        USN=sc.nextLine();
        System.out.print("Enter name:");
        name=sc.nextLine();
        System.out.print("Enter number of subjects:");
        n=sc.nextInt();
        credits=new int[n];
        marks=new int[n];
     
        for(int i=0;i<n;i++){
            System.out.print("Enter credits for subject"+(i+1)+":");
            credits[i]=sc.nextInt(); 
        }
        for(int i=0;i<n;i++){
            System.out.print("Enter marks for subject"+(i+1)+":");
            marks[i]=sc.nextInt();
        }
    }
  
    void display(){
        System.out.println("USN:"+USN);
        System.out.println("name:"+name);
        System.out.println("SGPA:"+calculateSGPA());
    }

  
    double calculateSGPA(){
        int totalcredits=0,weightedsum=0;
        for(int i=0;i<n;i++){

            int gradepoint;
            if(marks[i]>=90) gradepoint=10;
            else if(marks[i]>=80) gradepoint=9;
            else if(marks[i]>=70) gradepoint=8;
            else if(marks[i]>=60) gradepoint=7;
            else if(marks[i]>=50) gradepoint=6;
            else if(marks[i]>=40) gradepoint=5;
            else gradepoint=0;
            weightedsum+=gradepoint*credits[i];
            totalcredits+=credits[i];
        }
        return (double) (weightedsum/totalcredits);
    
    }
    public static void main(String[] args){
        Student s=new Student();
        s.accept();
        s.display();
        s.calculateSGPA();
    }

}