package cgpaCalculation;

import java.util.Scanner;

public class Cgpa_Percentage_Calculator 
{
	static int subjects;
	static int marks[];
	static float obtainedMarks = 0;
	static float maxMarks;
	static float totalMarks;
	static float cgpa;
	static int gradepoints[];
	static float obtainedGrades = 0;
	static String option;
	static float percentage;
	
	
	public static void main(String[] args)
	{	
		Scanner sc = new Scanner(System.in);
		
		
		System.out.println("Hey! Do you want to calculate percentage or cgpa?");
		option = sc.next();
		System.out.println("Your total number of subjects:");
		subjects = sc.nextInt();
		
		 marks = new int[subjects];
		 gradepoints = new int[subjects];
		
		System.out.println("Enter maximum marks per subject:");
		maxMarks = sc.nextInt();
		
		totalMarks = subjects * maxMarks;
	
	
		if(option.equals("cgpa"))
		{
			calculateCgpa();
		}
		else if(option.equals("percentage")) 
		{
			calculatePercetage();
		}
		else 
		{
			System.out.println("invalid");
		}
	}
	
	public static void calculateCgpa()
	{	
		Scanner sc = new Scanner(System.in);
		
		for(int i = 0; i < subjects; i++) 
		{
		System.out.println("Enter gradepoints:");
		gradepoints[i] = sc.nextInt();
		obtainedGrades += gradepoints[i];
		}
		
		cgpa = obtainedGrades / subjects;
		
		System.out.println("Your cgpa is:"+cgpa);
		
	}
	
	public static void calculatePercetage() 
	{	
		Scanner sc= new Scanner(System.in);
		
		for(int i = 0; i < subjects; i++) 
		{
		System.out.println("Enter marks:");
		marks[i] = sc.nextInt();
		obtainedMarks += marks[i];
		}
		percentage = (obtainedMarks/totalMarks) * 100;
		System.out.println("Your percentage is:" + percentage);
		
		if(percentage >= 80 && percentage <= 100)
		{
			System.out.println("Your grade is A");
		}
		else if(percentage >= 70)
		{
			System.out.println("Your grade is B");
		}
		else if(percentage >= 60)
		{
			System.out.println("Your grade is C");
		}
		else if(percentage >= 50 )
		{
			System.out.println("Your grade is D");
		}
		else if(percentage < 50)
		{
			System.out.println("Your grade is E");
		}
		
	}

}
