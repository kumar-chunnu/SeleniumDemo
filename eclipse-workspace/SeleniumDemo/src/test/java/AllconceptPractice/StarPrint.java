package AllconceptPractice;

public class StarPrint {
	
	static int alpha=65;
	static int no=1;

	public static void main(String[] args) {

		for (int i = 0; i <= 4; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print("*");
				
			}
			      System.out.println();
	    	}
		
/*		*
		**
		***
		****
		*****
*/		
	System.out.println("--------------");

		for (int i = 0; i <= 4; i++) {
			for (int j=4;j>=i;j--) {
				System.out.print("*");
		}
		           System.out.println();
		}
		
/*		*****
		****
		***
		**
		*
*/		
		
		
	System.out.println("--------");
	
	for (int i = 0; i <= 4; i++) {
		for (int j = 4; j>= i; j--) {
			System.out.print(" ");
			}
		for(int k=0;k<=i;k++) {
			System.out.print("*"); 
		 }
		      System.out.println();
    	 }
/*
	 *
    **
   ***
  ****
 *****

	*/
	
	System.out.println("----------");
	
	for (int i = 0; i <= 5; i++) {
		for (int j = 5; j>= i; j--) {
			System.out.print(" ");				
			}
		for(int k=0;k<=i;k++) {
			System.out.print(" *"); 
		 }
		      System.out.println();
    	 }
	
/*	   *
      * *
     * * *
    * * * *
   * * * * *
  * * * * * *
*/

		for (int i = 0; i <= 4; i++) {
			for (int j = 0; j <= i; j++) {
				System.out.print((char)(alpha+j)+" ");
			}
			      System.out.println();
	    	}
/*		
		A 
		A B 
		A B C 
		A B C D 
		A B C D E	
	*/
		
	System.out.println("-------");
	
	for (int i = 0; i <= 4; i++) {
		for (int j = 0; j <= i; j++) {
			System.out.print((char)(alpha)+" ");
		}
			alpha++;
		      System.out.println();
    	}
	
/*	A 
	B B 
	C C C 
	D D D D 
	E E E E E 
	
	*/
	
	}
}
