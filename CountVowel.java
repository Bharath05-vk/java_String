import java.util.*;
class CountVowel{
public static void main(String[] a){
Scanner sc=new Scanner(System.in);
System.out.print("enter the string: ");
String word=sc.nextLine();
int count = 0;
for(int i=0;i<word.length();i++)
{
char ch=Character.toLowerCase(word.charAt(i));
if((ch>='a')&&(ch<='z'))
{
switch(ch){
case 'a':
case 'e':
case 'i': 
case 'o':
case 'u':
count ++;
break;
}
}
}
System.out.println(count);
}
}