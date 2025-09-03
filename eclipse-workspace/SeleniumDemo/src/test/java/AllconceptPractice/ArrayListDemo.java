package AllconceptPractice;

import java.util.ArrayList;

public class ArrayListDemo {

	public static void main(String[] args) {

	ArrayList<Object> mylist=new ArrayList<Object>();
	mylist.add(100);
	mylist.add("raman");
	mylist.add('A');
	mylist.add(true);
	mylist.add(null);
	mylist.add(100);
	
	System.out.println(mylist.size());
	System.out.println(mylist);
	
	
	
//	for(int i=0;i<mylist.size();i++) {
//		System.out.println(mylist.get(i));
//	}
		
	}

}
