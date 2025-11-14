import java.util.Scanner;
public class Dias{
	public static void main (String args[]){
		int dias[] = new int[12];
		Scanner sc = new Scanner(System.in);
 		for(int i=0;i<12;i++){
 		System.out.println("\tIngresa los días del mes: ");
 		dias[i]= sc.nextInt();
  		System.out.println("\tLos dias son " + dias[i]);
 		}
	}
}