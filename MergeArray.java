package Arrays;

import java.util.*;

public class MergeArray {
	public static void main(String[] args) {
		int[]a= {1,2,3,4,5,6,7};
		int[]b= {8,9,10,11,12,13,14};
		int[]merge=new int[a.length+b.length];
		for(int i=0,x=0,y=0;i<merge.length;i++) {
			if(x<a.length) {
				merge[i]=a[x++];
			}else if(y<b.length) {
				merge[i]=b[y++];
			}
		}
		System.out.println(Arrays.toString(merge));
	}
}
