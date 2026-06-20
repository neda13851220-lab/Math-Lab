import java.util.Scanner;

public class P32 {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.print("s= ");
        String s = input.next();

        double r = ML32(s);
        System.out.println(r);
    }

    public static double ML32(String s){

        if(s == null || s.length() == 0)
            return 0;

        String A[]=new String[100];
        int cA=P31.Split(s,A);

        String a[]=new String[100];

        for(int x=0;x<cA;x++){
            a[x]=Analysis(A[x]);
        }

        //محاسبه ی + و -
        String r="";

        for(int x=0;x<cA;x++){

            if(a[x]==null || a[x].length()==0)
                continue;

            if(a[x].charAt(0)=='+' || a[x].charAt(0)=='-')
                r=r+a[x];
            else
                r=r+"+"+a[x];
        }

        return P31.ML31(r);

    }//end of ML32

//متد های کمکی
//______________________________________________________________________________________________________________________
    public static String Analysis(String s){

        if(s==null || s.length()==0)
            return s;

        // اگر توان داشت
        int ip= IndexOf(s,0,s.length(),'^');

        while(ip >= 0 ) {

            int l = Left(s,ip-1);
            int r = Right(s,ip+1);

            double x = P31.ParseDouble(SubString(s,l,ip));
            double y = StrToInt(SubString(s,ip+1,r));

            double n=1;
            for(int i=1;i<=y;i++)
                n=n*x;

            String m=n+"";

            s = SubString(s,0,l) + m + SubString(s,r,s.length());

            ip= IndexOf(s,0,s.length(),'^');
        }

        //اگه توان نداشت (* و /)
        int im = MulDiv(s);

        while(im >= 0){

            int l = Left(s,im-1);
            int r = Right(s,im+1);

            double a = P31.ParseDouble(SubString(s,l,im));
            double b = P31.ParseDouble(SubString(s,im+1,r));

            double c;

            if(s.charAt(im)=='*')
                c = a*b;
            else
                c = a/b;

            String m = c+"";

            s = SubString(s,0,l) + m + SubString(s,r,s.length());

            im = MulDiv(s);
        }

        return s;
    }

    // اولین * یا / که تو رشته هست
    public static int MulDiv(String s){

        for(int x = 0; x <s.length(); x++){
            if(s.charAt(x)=='*' || s.charAt(x)=='/')
                return x;
        }

        return -1;
    }//end of MulDiv

    //  عدد سمت چپ
    public static int Left(String s, int x){

        int p= x;

        while(p>=0){
            char c=s.charAt(p);
            if((c>='0' && c<='9') || c=='.')
                p--;
            else
                break;
        }

        if(p>=0 && (s.charAt(p)=='+' || s.charAt(p)=='-'))
            return p;

        return p+1;
    }//end of Left


    //  عدد سمت راست
    public static int Right(String s, int x){

        int p= x;

        if(p<s.length() && (s.charAt(p)=='+' || s.charAt(p)=='-'))
            p++;

        while(p<s.length()){
            char c=s.charAt(p);
            if((c>='0' && c<='9') || c=='.')
                p++;
            else
                break;
        }

        return p;
    }//end of Righ


    public static int IndexOf(String s, int n1, int n2, char c) {

        int r = -1;

        for (int x = n1; x < n2; x++) {
            if (c == s.charAt(x)) {
                r = x;
                break;
            }
        }

        return r;
    }//end of IndexOf


    public static String SubString(String s, int n1, int n2) {

        String r = "";
        for (int x = n1; x < n2; x++)
            r = r + s.charAt(x);
        return r;
    }//end of SubString

    public static int StrToInt(String s) {

        int p=0;
        for(int x=0;x<s.length();x++)
            p=p*10+(s.charAt(x)-'0');
        return p;
    }//end of StrToInt

}//end of class
