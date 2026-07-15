import java.util.*;
public class Main{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter array size (for N×N array): ");
        int n = sc.nextInt();
        int arr[][] = new int[n][n];
        System.out.println("Enter the array elements: ");
        for(int i = 0;i<n;i++)
        {
            for(int j = 0;j<n;j++)
            {
                arr[i][j] = sc.nextInt();
            }
        }
        System.out.println("Enter a number to highlight (even number 2–16): ");
        int highLight = sc.nextInt();
        int count = 0;
        for(int i = 0;i<n;i++)
        {
            for(int j = 0;j<n;j++)
            {
                if(arr[i][j] == highLight && highLight % 2==0)
                {
                    System.out.print("["+arr[i][j]+"]" + " ");
                    count++;
                }
                else
                {
                    System.out.print(arr[i][j] + " ");
                }
            }
            System.out.println();
        }
        System.out.println("Number "+highLight+" appeared "+count+" times.");
    }
}
