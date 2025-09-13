class Aaa
{
int area(int I,int b)
{
return I*b;
}
}
class methodDemo
{
public static void main(String args[])
{
Aaa a1=new Aaa();
int r=a1.area(10,20);
System.out.println("the area is:"+r);
}
}