import java.util.Scanner;

public class findLongestWord

{
	public static void main(String[] args)
	{
		Scanner kb = new Scanner(System.in);
		
		//declare
		
		System.out.print("\nEnter a sentence " );
		String sentence = kb.nextLine();
		
		String longword = findLongestWord(sentence);
		
		System.out.println("The longest words is " + longword);
		
	}
	
	public static String findLongestWord(String str)
	{
		String longestword = "";
		String temp = "";
		
		for(int i = 0; i < str.length(); i++)
		{
			char ch = str.charAt(i);
			
			if(!Character.isWhitespace(ch))
			{
				temp += ch;
			}
			else
			{
				temp = "";
			}
				if(temp.length() > longestword.length())
				{
					longestword = temp;
				}
		}
		
		return longestword;
	}
}