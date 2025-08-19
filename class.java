import java.util.*;
static void unipolarnrz(int[]data)
{
    System.out.println("Unipolar coding");
    for (int bit:data)
    {
        if(bit==1)
        System.out.print("+1");
        else
         System.out.print("0");
    }
     System.out.println();
}
static void polar(int[]data)
{
    System.out.println("polar encoding");
    for(int bit:data)
    {
        if(bit==1)
         System.out.print("+1");
         else
          System.out.print("-1");
    }
    System.out.println();
}
static void manchester(int[]data)
{
     System.out.println("manchester encoding");
     for(int bit:data)
    {
        if(bit==1)
         System.out.print("+1-1\t");
         else
          System.out.print("-1+1");
    }
    System.out.println();
}
static void diffmanchester(int[]data)
{
     System.out.println("difffmanchester encoding");
     int leasttran=1;
     for(int bit:data)
    {
        if(bit==1)
         System.out.print("-1+1\t");
         else{
          System.out.print(leasttran ==1 ? "-1,+1":"+1-1");
         }
         leasttran=-leasttran;
    }
    System.out.println();
}
public static void main(String[] args)
{
    Scanner sc=new Scanner(System.in);
    System.out.println("enter the number of bits");
    int n=sc.nextInt();
     System.out.print(" enter the binar data in bits");
     int[] data=new int[n];
     for(int i=0;i<n;i++)
     {
        data[i]=sc.nextInt();
     }
     System.out.print("choose the line code");
     System.out.print("1:unipolar");
     System.out.print("2:polar");
     System.out.print("3:Manchester");
     System.out.print("4:diffManchester");
     System.out.print("Enter the choice");
     int choice=sc.nextInt();
     switch(choice){
        case 1:
            unipolarnrz(data);
            break;
        case 2:
             polar(data);
            break;
        case 3:
            manchester(data);
             break;
        case 4:
            diffmanchester(data);
             break;
        default:
            System.out.print("Invalid input");
     }
     sc.close();
} 