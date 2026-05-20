package Number;

import java.util.Scanner;

public class Table {
static Scanner sc=new Scanner(System.in);
public static void main(String[] args) {
	
	System.out.println("Enter a no table");
	int no=sc.nextInt();
	for(int i=1;i<=20;i++) {
		System.out.println(no+" x "+ i+" = "+ i*no);
	}
}
}
