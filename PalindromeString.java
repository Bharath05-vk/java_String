import java.util.*;
public class PalindromeString {
    public static void main(String[] args) {
Scanner sc=new Scanner(System.in);
System.out.print("enter the string: ");

        String s = sc.nextLine();
        String b=s;

        char[] arr = s.toCharArray();
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            char temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        String reversed = new String(arr);
        System.out.println(reversed);
    
if(reversed.equals(b))
{
System.out.println("given string is palindrome");
}
else
{
System.out.println("given string is not palindrome");
}
}
}