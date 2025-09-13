class A
{
int I=10,b=20;
int area()
{
return I*b;
}
int area(int I,int b)
{
return I*b;
}
}
class overmethoddemo
{
public static void main(String args[])
{
A a1=new A();
int r1=a1.area();
System.out.println("The area is:"+r1);
int r2=a1.area(5,20);
System.out.println("The area is:"+r2);
}
}