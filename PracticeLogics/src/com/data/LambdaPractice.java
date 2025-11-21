package com.data;

interface C{
	 void sum(int a);
}

 interface Hello {
	void Hello();
}
public class LambdaPractice {
	
	public static void main(String...s) {
	C c=	(a)->System.out.println(a);
	c.sum(10);
	
	Hello h=()->System.out.println("Hello");
	h.Hello();
	}

}
