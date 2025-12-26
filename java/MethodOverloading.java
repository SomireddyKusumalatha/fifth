public class MethodOverloading {
    void add(int a,int b)
    {
        System.out.println(a+b);
    }
    void add(int a,float b)
    {
        System.out.println(a+b);
    }
    void add(int a,double c)
    {
        System.out.println(a+c);
    }
    
}
    class Calculator
    {
     public static void main (String[]args)
     {
        MethodOverloading C=new MethodOverloading();
        C.add(100,200);
        C.add(100,100.20f);
        C.add(100,89.78978456);
     }
    }
