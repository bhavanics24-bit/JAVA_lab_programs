public class Quadratic{
    public static void main(String args[])
    {
        int a=1;
        int b=2;
        int c=2;
        double d;
        double root1;
        double root2;
        d=b*b-4*a*c;
        if(d==0)
        {
            root1=-b/2*a;
            System.out.println("THE ROOTS ARE REAL AND EQUAL");
            System.out.println("the roots are"+root1);
        }
        else if(d>0)
        {
            root1=(-b+Math.sqrt(d))/2*a;
            root2=(-b-Math.sqrt(d))/2*a;
            System.out.println("THE ROOTS ARE REAL AND DISTINCT");
            System.out.println("The roots are"+root1+ "and" +root2);
        }
        else{
            System.out.println("THE ROOTS ARE IMAGINARY");
        }
    }
}