/* print prime numbers from 1 to n. */

import java.util.Scanner;
public class PrintPrimeNumbers
{
	public static void main(String x[])
	{
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter n.");
		int n = sc.nextInt();

		for(int i=1;i<=n;i++)
		{
			boolean isPrime = true;
			if(i<=1)
			{
				isPrime = false;
			}
			else
			{
				for(int j=2;j<i;j++)
				{
					if(i%j==0)
					{
						isPrime = false;
						break;
					}
				}
			}
			if(isPrime)
			{
				System.out.println(i);
			}
		}
	}
}