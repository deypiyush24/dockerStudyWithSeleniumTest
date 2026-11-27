package Pages.Questions;

import java.util.ArrayList;
import java.util.Collections;

public class Check {


    static void main() {
        String s = "cbbd";
        s = s.toLowerCase();

       ArrayList<String> list = new ArrayList<>();
        if( s.length() > 2)
        {

            for(int i =0 ; i<s.length(); i++)
            {

                for(int j= i+1; j<s.length();j++)
                {
                    String subString = s.substring(i,j);
                    StringBuilder builder = new StringBuilder(subString);
                    String reverseString = String.valueOf(builder.reverse());
                    if(reverseString.equalsIgnoreCase(subString))
                    {
                        list.add(subString);
                    }

                }
            }

        }

        int maxValue = Integer.MIN_VALUE;

        for(String eachValue : list)
        {
            maxValue = Integer.max(maxValue,eachValue.length());
        }

        for(String value : list)
        {
            if(value.length() == maxValue)
            {
                System.out.println(value);
            }
        }



//        System.out.println(list);
//
//        System.out.println(list.get(list.size()-1));





    }
}
