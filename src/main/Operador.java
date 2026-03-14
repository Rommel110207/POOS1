package main;

public class Operador
{

    public static void main(String[] args)
    {

        int n1 = 8,n2= 5;
        String Num1, Num2;
        Num1= ""+n1;
        Num2= ""+n2;
        System.out.println(Num1+"+" +Num2 + "="+ (Num1+Num2));
        System.out.println(n1+"+"+n2+" = "+(n1+n2));
        System.out.println(n1+"+"+n2+" = "+(n1-n2));
        System.out.println(n1+"+"+n2+" = "+(n1*n2));
        System.out.println(n1+"+"+n2+" = "+((double) n1/(double) n2));
        System.out.println(n1+"%"+n2+" = "+(n1%n2));
        System.out.println(n1<n2);
        System.out.println(n1>n2);
        System.out.println(n1<=n2);
        System.out.println(n1>=n2);
        System.out.println(n1==n2);
        System.out.println(n1!=n2);




    }

}
