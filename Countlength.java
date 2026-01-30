import java.util.*;
class Countlength{
public static void main(String[] a){
Scanner sc=new Scanner(System.in);
System.out.print("enter the string: ");
String word=sc.nextLine();
int count = 0;
for(int i=0;i<word.length();i++)
{
count=count+1;
}
System.out.println(count);
}
}