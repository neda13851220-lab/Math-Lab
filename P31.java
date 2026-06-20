import java.util.Scanner;

public class P31 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("S= ");
        String s = input.next();

        double x=ML31(s);
        System.out.print("s= "+x);

    }//end of main

    public static double ML31(String s){

        if(s == null || s.length() == 0)
            return 0;

        String A[] = new String[100];
        int cA =Split(s , A);

        double n = 0;

        for(int x = 0; x < cA; x++){
            n = n + ParseDouble(A[x]);
        }

        return n;

    }//end of KL31

//متد های کمکی
//______________________________________________________________________________________________________________________
    public static int Split(String a , String A[]){

        String r="";
        int ca=0;

        for(int x=0;x<a.length();x++){

            if(a.charAt(x)=='+' || a.charAt(x)=='-'){
                A[ca++]=r;
                r="";
            }

            else
                r=r+a.charAt(x);
        }

        A[ca++]=r;

        if(a.charAt(0)=='+' || a.charAt(0)=='-'){
            for(int x=0;x<ca-1;x++)
                A[x]=A[x+1];
            ca--;
        }
        else
            a='+'+a;

        int cA=0;

        for(int x=0;x<a.length();x++){

            if(a.charAt(x)=='+')
                A[cA]='+'+A[cA++];

            else if(a.charAt(x)=='-')
                A[cA]='-'+A[cA++];

        }

        return cA;

    }//end of Split

    public static double ParseDouble(String s){

        double q = 0;
        int x = 0;
        boolean negative = false;

        if(s.charAt(0) == '-') {
            negative = true;
            x = 1;
        }
        else if(s.charAt(0) == '+') {
            x = 1;
        }

        //بخش صحیح
        while (x < s.length() && s.charAt(x) != '.') {
            q = q * 10 + (s.charAt(x) - '0');
            x++;
        }

        if (x < s.length() && s.charAt(x) == '.') {
            x++;

            double p = 0;
            double c = 1;

            //بخش اعشاری
            while (x < s.length()) {
                p = p * 10 + (s.charAt(x) - '0');
                c =c* 10;
                x++;
            }

            q = q + p / c;
        }

        if (negative)
            q = -q;

        return q;

    }//end of ParsDouble

}//end of class
