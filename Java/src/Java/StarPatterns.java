package Java;

public class StarPatterns {

	public static void main(String[] args) {
		int n = 5;
		
		// right triangle pattern
		for (int i=1; i<=n; i++)
		{
			for (int j=1; j<=i; j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		// inverted right triangle
		for (int i=n; i>=1; i++)
			{
				for (int j=1; j<=i; j++)
				{
					System.out.print("*");
				}
				System.out.println();
			}
			
		// pyramid pattern
		for (int i=1; i<=n; i++)
		{
			for (int j=1; j<=n-i; j++)
			{
				System.out.print(" ");
			}
			for (int j=1; j<=(2*i-1); j++)
			{
				System.out.print("*");
			}
			System.out.println();
		}
		
		// inverted pyramid
		for (int i = n; i >= 1; i--) 
		{
            for (int j = 0; j < n - i; j++) 
            {
                System.out.print(" ");
            }
            for (int k = 1; k <= (2 * i - 1); k++) 
            {
                System.out.print("*");
            }
            System.out.println();
        }
 
		// diamond
		// Upper pyramid
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++)
                System.out.print("*");
            System.out.println();
        }

        // Lower inverted pyramid
        for (int i = n - 1; i >= 1; i--) {
            for (int j = 1; j <= n - i; j++)
                System.out.print(" ");
            for (int k = 1; k <= 2 * i - 1; k++)
                System.out.print("*");
            System.out.println();
        }

	}

}
