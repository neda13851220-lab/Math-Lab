import java.util.Scanner;

public class P33 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("s= ");
        String s = input.next();

        double r = ML33(s);
        System.out.println(r);

    }//end of main

    public static double ML33(String s){

        if(s == null || s.length() == 0)
            return 0;


        int lp =IndexOf2(s,'(');

        while(lp != -1){

            int rp = P32.IndexOf(s, lp +1, s.length(), ')');

            String mid = P32.SubString(s, lp +1, rp);

            double v = P32.ML32(mid);

            String left = P32.SubString(s,0, lp);
            String right = P32.SubString(s,rp+1,s.length());

            s = left + v + right;

            lp = IndexOf2(s,'(');
        }

        return P32.ML32(s);

    }//end of ML33

//متد کمکی
//______________________________________________________________________________________________________________________
    public static int IndexOf2(String s, char c) {

        int r = -1;

        for (int x = s.length()-1; x >= 0; x--) {

            if (c == s.charAt(x)) {
                r = x;
                break;
            }

        }

        return r;
    }//end of IndexOf2

}//end of class
