import java.util.Scanner;
class Max
{
	public static void main(String [] args)
	{
		Scanner sc=new Scanner(System.in);
		System.out.println("ENTER THE ARRAY SIZE :");
		int size= sc.nextInt();
		int arr []=new int[size];
		
			for(int i=0;i<arr.length;i++)
			{
				System.out.println("Enter the" +i+ "the value");
				arr[i]=sc.nextInt();
			}
		int max=arr[0];
	for(int i=0;i<arr.length;i++)
	{
		 if(arr[i] > max)
		{
		    max=arr[i];
			System.out.println(" maximum value is :" +max);
				
		}
		
	}
		
 }
}
		
	
