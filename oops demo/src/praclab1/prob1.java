package praclab1;

import java.util.*;
class student
{
  String name;
  int rollno;
  int[] marks;
   void setInfo(String name,int rollno,int[] marks)
  {
    this.name=name;
    this.rollno=rollno;
    this.marks=marks;
  }
   void getInfo()
  {
    System.out.println("The name of student is " +name);
    System.out.println("The roll no of student is " +rollno);
    System.out.println("Marks of the student is ");
    for(int mark : marks)
    {
      System.out.println(mark +" ");
    }
  }
}
public class prob1 {
  public static void main(String args[])
  {
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter the name of the student: ");
    String name=sc.next();
    System.out.println("Enter the roll no of the student: ");
    int rollno=sc.nextInt();
    System.out.println("Enter the number of subjects: ");
    int n=sc.nextInt();
    int[] marks=new int[n];

    System.out.println("Enter the marks of "+n +"subjects");
    
    for(int i=0 ;i<n ;i++)
    {
      marks[i]=sc.nextInt();
    }
    student student1=new student();
    student1.setInfo(name,rollno,marks);
    student1.getInfo();
    
    sc.close();
  }

}
