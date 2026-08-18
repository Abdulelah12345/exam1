import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
//Q1 Write a Java program that accept three numbers from the user and print the largest number .
        Scanner sc=new Scanner(System.in);
        int num1,num2,num3;
        System.out.println("Enter the First number: ");
        num1=sc.nextInt();
        System.out.println("Enter the Second number: ");
        num2=sc.nextInt();
        System.out.println("Enter the Third number: ");
        num3=sc.nextInt();
        sc.nextLine();
        if(num1>num2&&num1>num3){
            System.out.println("The largest number is: "+num1);


        }else if(num2>num3&&num2>num1){
            System.out.println("The largest number is: "+num2);

        }else{
            System.out.println("The largest number is: "+num3);

        }

//Q2 Write a Java program that accept a String and a number from the user, then print the character at the given index( the number) .
        String name;
        int index;
        System.out.println("Enter a String: ");
        name=sc.nextLine();
        System.out.println("Enter a number: ");
        index=sc.nextInt();
        System.out.println("Your Character based on the number is: "+name.charAt(index));

//Q3
        ArrayList<Integer> digits=new ArrayList<>();
        int num,sum=0;
        System.out.println("Enter a number as much as you want: ");
        System.out.println("if you want to stop enter -1");
        do {
            num=sc.nextInt();
            if(num!=-1){
                digits.add(num);
                sum=sum+num;
            }


        }while(num!=-1);
        System.out.println("the total number is: "+sum);
        System.out.println();


    //Q4: Write a Java program to determine whether each number in a given array is positive or negative.

         int[] arr={10, -21 , 30, 31, -25};

         for(int i=0;i<arr.length;i++){
            if(arr[i]>0){
                System.out.println(arr[i]+" is a Positive number ");
                System.out.println();
            }else if(arr[i]<0){
                System.out.println(arr[i]+" is Negative number ");
                System.out.println();
            }else{
                System.out.println("it is a zero");
                System.out.println();;
            }
         }

    //Q5: Write a Java program to find the shortest word in a given array of strings

        String[]arr2={"Tuwaiq","Bootcamp","Student","JAVA"};
        String smallest=arr2[0];

        for(int j=0;j< arr2.length;j++){

            if(smallest.length()>arr2[j].length()){
                     smallest=arr2[j];
            }
         }
        System.out.println("The smallest word in The Array is: "+smallest);




    }
}