
//Given a positive integer $N$, find the decimal value of the number obtained by toggling all bits in its binary representation.

import java.util.*;
public class Binary
{
	public static void main(String[] args) {
		int n=10;String s="";
		String bin=Integer.toBinaryString(n);
		for (char c:bin.toCharArray()){
		    if (c=='1')
		     s=s+"0";
		    else s=s+"1";
		}
		//System.out.println(s);
		System.out.println(Integer.parseInt(s,2));
	}
}