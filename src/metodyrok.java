import java.util.Arrays;
import java.util.Locale;
import java.util.Random;
import java.util.Scanner;

public class metodyrok {
    public static void main(String[] args) {
// int [] massiv={223,332,10,20,30,40};
// int result= arr(massiv);
//        System.out.println("samoe minimalnoe chislo:"+result);
//    }
//    public  static  int arr(int [] chislo){
//       int m=chislo[0];
//       for (int i=0; i< chislo.length;i++) {
//           if (chislo[i]<m){
//               m=chislo[i];
//           }
//       }
//       return m;
//    }
//        int [] a=new  int[5];
//        fillArray(a,5,100);
//        System.out.println(Arrays.toString(a));
//    }
//    public  static  void fillArray(int [] array,int min,int max) {
//        Random random = new Random();
//        for (int i = 0; i < array.length; i++) {
//            array[i] = random.nextInt(max - min + 1) + min;
//        }
//    }


        System.out.println(robot(5,false," Akylai","Talant"," Saikal"," Ali"," Aika"," Maral"));

    }

    public static String robot(int l,boolean b,String ... varargs) {
        boolean p = false;
        String j = "";
        for (int i = 0; i < varargs.length; i++) {
            if (l == i) {
                j += varargs[i];
                p = true;
            }
        }
        if (!p) {
            System.out.println("nety indexa v massive!");
        }

        if (b = true) {
            return j.toUpperCase();
        }
        return j.toLowerCase();


}}






