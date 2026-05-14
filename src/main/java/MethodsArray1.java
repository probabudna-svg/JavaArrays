public class MethodsArray1 {
    public static String arraySum(char[] ar){
        String res = "";//empty string (пустой стринг не null)
        for (char c: ar){
            res = res + c;
            //res +=c;
        }
        return  res;
    }
    /*
    ar-[]{'h', 'e', 'l', l, 'o'};
                          c
     */

    public static String arraySum(String[] ar){
        String res = "";//empty string (пустой стринг не null)
        for (String s:ar){
            res = res + s + " ";
        }
        res +=".";
        return res;
    }
    /*
            0        1       2
    ar->["Hello"]["course"]["QA"]
                              s
             "Hello course QA ."
     */

    public static int arraySum(int[] ar){
        int sum = 0;
        for (int num: ar){
            sum = sum + num;
            //sum += num;
        }
        return sum;
    }

    public static byte arraySum(byte[] ar){
        byte sum = 0;
        for (byte num: ar){
            //sum = sum + num;
            sum += num;
        }
        return sum;
    }

    public static double arraySum(double[] ar){
        double sum = 0;
        for (double num: ar){
            //sum = sum + num;
            sum += num;
        }
        return sum;
    }

    public static float arraySum(float[] ar){
        float sum = 0;
        for (float num: ar){
            //sum = sum + num;
            sum += num;
        }
        return sum;
    }

    public static byte arraySum(boolean[] ar){
        byte sum = 0;
        for (boolean num: ar){
            //sum = sum + num;
            if (num == true)
                sum += 1;
        }
        return sum;
    }



}

/*
HW


4.ADVANCE
public static byte arraySum(boolean[] ar)
ar-> {true,false,true,false};
        1    0     1    0
return sum of 1, when true.

 */
/*
     int sum =26
     0  1  2  3  4  5   6   7 ar.length = 7
ar->[9][6][2][1][7][4][-3]
                       num

 */
