package AllconceptPractice;

public class UpperLowerCount {

	public static void main(String[] args) {
		
		String str="Welcome To JAVA";
		int lowercase=0;
		int uppercase=0;
		char ch;
		
		for(int i=0;i<str.length();i++)
		{
			ch=str.charAt(i);
			int asciivalue=(int)ch;
			
				if(asciivalue >=65 && asciivalue <=90)
				{
					uppercase++;
				}
				else if (asciivalue >=97 && asciivalue <=122) 
				{
					lowercase++;
				}
		}
		System.out.println("Total no of uppercase :"+uppercase);
		System.out.println("Total no of lowercase :"+lowercase);
		
	}
}
