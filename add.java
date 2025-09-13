class add
{
public static void main(String x[]);
{
int p,q;
if(x.length==0)
{
System.out.println("pass argument...!");
System.exit(0);
}
p=Integer.parseInt(x[0]);
q=Integer.parseInt(x[1]);
System.out.println("The result is:"+(p+q));
System.out.println("The result is:"+(p-q));
System.out.println("The result is:"+(p/q));
}
}