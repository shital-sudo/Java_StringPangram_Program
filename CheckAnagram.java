package com.tka.stringtask;

import java.util.Arrays;

public class CheckAnagram {

    public void checkAnagram(String s1, String s2) {

        s1 = convertToLowerCase(s1);
        s1 = removeDigit(s1);
        s1 = removeSpace(s1);
        s1 = removeSpecialSymbols(s1);

        s2 = convertToLowerCase(s2);
        s2 = removeDigit(s2);
        s2 = removeSpace(s2);
        s2 = removeSpecialSymbols(s2);

        char ch1[] = s1.toCharArray();
        char ch2[] = s2.toCharArray();

        Arrays.sort(ch1);
        Arrays.sort(ch2);

        String t1 = new String(ch1);
        String t2 = new String(ch2);

        if (t1.equals(t2))
            System.out.println("String is Anagram");
        else
            System.out.println("String is Not a Anagram");
    }

    public String convertToLowerCase(String s) {
        return s.toLowerCase();
    }

    public String removeDigit(String s) {
        return s.replaceAll("[0-9]", "");
    }

    public String removeSpace(String s) {
        return s.replaceAll("\\s", "");
    }

    public String removeSpecialSymbols(String s) {
        return s.replaceAll("[^a-zA-Z]", "");
    }
}

		
		System.out.println(s1);
		s2 = convertToLowerCase(s2);
		s2 = removeDigit(s2);
		s2 = removeSpace(s2);
		s2 = removeSpecialSymbols(s2);
		System.out.println(s2);
		
		char ch1[]=s1.toCharArray();
		char ch2[]=s2.toCharArray();
		
		Arrays.sort(ch1);
		Arrays.sort(ch2);
		
		System.out.println(ch1);
		System.out.println(ch2);
		
		String t1=ch1.toString();
		String t2=ch2.toString();
		System.out.println(t1);
		System.out.println(t2);
		
		if(t1.equals(t2))
			System.out.println("String is a Anagram ");
		else
			System.out.println("String is Not a Anagram");
		
		

	}

}
