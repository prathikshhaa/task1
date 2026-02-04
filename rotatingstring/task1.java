package learningjava;

import java.util.Scanner;

public class task1 {
    public static void main (String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.print("Enter a string:");
        String str=sc.next();
        System.out.print("No of Rotations:");
        int rotation = sc.nextInt();
        rotation = rotation % str.length();
//        for(int i=0;i<rotation;i++){
//            str=str.substring(1)+str.charAt(0);
//        }
        str=str.substring(rotation)+str.substring(0,rotation);
        System.out.println("Result:"+str);
    }

    public static class Library {
    }
}
