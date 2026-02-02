/*check whether a number is prime or not.*/

import java.util.Scanner;
public class CheckPrime
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter a number.");
		int number = sc.nextInt();
		if(number<=1)
		{
			System.out.println("NOT A PRIME NUMBER.");
		}
		else
		{
			boolean isPrime = true;
			for(int i=2;i<number;i++)
			{
				if(number % i == 0)
				{
					isPrime = false;
					break;
				}
			} 
			if(isPrime)
			{
				System.out.println("PRIME NUMBER.");
			}
			else
			{
				System.out.println("NOT A PRIME NUMBER.");
			}
		}
	}
}