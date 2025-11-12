import java.util.Scanner;


public class Main{
	public static void main(String[] args){
	   Scanner obj= new Scanner(System.in);

      System.out.print("Enter number of students: ");
      int n = obj.nextInt();

	  obj.nextLine();
	  
	  Student[] s= new Student [n];
	  
	  for(int i=0;i<n;i++){
		 System.out.println("Enter Student details " + (i+1)+ ":" );


         System.out.print("Enter ID:");
		 int id =obj.nextInt();
		 obj.nextLine();
		 
		 System.out.print("Enter Name: ");
		 String name =obj.nextLine();
		 
		 System.out.print("Enter Age:  ");
		 int age=obj.nextInt();
		 obj.nextLine();
		 
		 System.out.print("Enter Cgpa:");
		 double cgpa=obj.nextDouble();
		 obj.nextLine();
		 
		 s[i]=new Student();
		 s[i].setId(id);
		 s[i].setId(age);
		 s[i].setName(name);
		 s[i].setCgpa(cgpa);

		 
	  }

	   System.out.println("=====Student Info=======");
	   for(int i= 0; i<n; i++){
		 System.out.println("Stident"+(i+1)+":");
		 s[i].show();
		   
	   }
		
		obj.close();
	}
	
}