import java.lang.*;

public class Student{
	private int id;
	private String name;
	private int age;
	private double cgpa;
	
	
    public Student(){}
	
	public Student(int id, String name, int age, double cgpa){
		this.id=id;
		this.name=name;
		this.age=age;
		this.cgpa=cgpa;
		
	}
	
	public void setId(int id){
		this.id=id;
		
	}
	
	public int getId(){
	  return id;	
	}
	
	public void setName(String name ){
	 this.name=name;	
		
	}
	
	public String getName(){
		return name;
	}	
	
	public void setAge(int age){
	 this.age=age;	
	}
	
	public int getAge(){
		return age;
	}
	
	public void setCgpa(double cgpa){
		this.cgpa=cgpa;
	}
	
	public double getCgpa(){
		return cgpa;
	}
	
	
	public void show(){
		System.out.println("Id   :"+id);
		System.out.println("Name :"+name);
		System.out.println("Age   :"+age);
		System.out.println("Cgpa :"+cgpa);
		
		
	}
}
