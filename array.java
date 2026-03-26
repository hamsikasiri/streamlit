import java.util.Scanner;
public class Array
{
	public static void main(String[]args){
	Scanner sc=new Scanner(System.in);
	int[] marks=new int[5];

	System.out.println("Enter marks of 5 student:");
	for (int i=0;i<marks.length;i++)

	{
		marks[i]=sc.nextInt();
	}
	System.out.println("You entered:");
	for (int i=0;i<marks.length;i++)
	{
		System.out.println(marks[i]);
	}
}
}


