class duplicate{
public static void main(String[] a){
String s="bharath";
String res="";
int freq[]=new int[256];

for(int i=0;i<s.length();i++)
{
char ch=s.charAt(i);
if(freq[ch]==0)
{
res=res+ch;
freq[ch]++;
}

}
System.out.println(res);
}
}