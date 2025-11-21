package com.data;

import java.util.Arrays;

public class Annagram {
	public static void main(String...s) {
String first="evil";
String second = "veil";

char[]a=first.toCharArray();
Arrays.sort(a);


char[]b=second.toCharArray();
Arrays.sort(b);
System.out.println(a);
System.out.println(b);

if(b.length==a.length) {
	Boolean c=Arrays.equals(a,b);
	System.out.println(c+" is annagram number");
}else
System.out.println("not anagram");

}
}