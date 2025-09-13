public class Quadratic
{
public static void main(String args[])
{
Scanner S=new Scanner(System.in);
System.out.println("enter the values a,b,c");
double a=s.nextDouble();
double b=s.nextDouble();
double c=s.nextDouble();
double r1=0,r2=0;                         
double d=b*b-4*a*c;
if(d>0)
{
r1=(-b+Math.sqrt(d)/(2*a));
r2=(-b-Math.sqrt(d)/(2*a));
System.out.println("The equation has two roots"+r1+"and"+r2);
}
if(d==0)
{
r1=r2=-b/(2*a);
System.out.println("The equation roots are"+r1+"and"+r2);
}
If(d<0)
System.out.println("The equation has imaginary roots");
}
}
