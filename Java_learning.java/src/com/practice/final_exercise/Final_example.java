package com.practice.final_exercise;

// final used for variable, method and class vera yaru namba code ahh 
//inherit panii use pana kudathunu naa final pota use pana mudiyathu ehhh so final use panikala anga.

final class calu{
	final public void show() {
		System.out.println("in class calu");
	}
	public void add(final int a, int b) {
		System.out.println(a+b);
	}
}

public class Final_example {
	public static void main(String[] args) {
		calu obj = new calu();
		obj.add(9, 2);
		obj.show();
	}

}
