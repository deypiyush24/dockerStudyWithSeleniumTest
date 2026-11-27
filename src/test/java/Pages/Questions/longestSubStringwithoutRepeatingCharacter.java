package Pages.Questions;
import java.util.*;


public class longestSubStringwithoutRepeatingCharacter {


    static void main() {
        /*Given a string s, find the length of the longest substring without duplicate characters.
        Example 1:

        Input: s = "abcabcbb"
        Output: 3
        Explanation: The answer is "abc", with the length of 3. Note that "bca" and "cab" are also correct answers.
        Example 2:

        Input: s = "bbbbb"
        Output: 1
        Explanation: The answer is "b", with the length of 1.
        Example 3:

        Input: s = "pwwkew"
        Output: 3
        Explanation: The answer is "wke", with the length of 3.
        Notice that the answer must be a substring, "pwke" is a subsequence and not a substring 8?

         */

//        String str = "abcabcbb";
//        String str = "pwwkew";
//
//        for(int i=0;i < str.length();i++) {
//            //
//
//            for(int j=i;j < str.length();j++)
//            {
//                String substring = str.substring(j,i+1);
//                HashMap<Character,Integer> map = new HashMap<>();
//                for(char c :  substring.toCharArray()){
//                    map.merge(c,1,Integer::sum);
//                }
//
//            }
//
//        }

        String input1 = "Piyush is good";
        String [] strArray = input1.split("");

        Arrays.stream(strArray).forEach(str -> System.out.println(str));

        String input = "Java is Good";
        // Remove Duplicates
        String [] strArry = input.trim().toLowerCase().split(" ");
        StringBuilder sb = new StringBuilder();
        for ( String eachValue : strArry)
        {
            LinkedHashMap<Character, Integer> map = new LinkedHashMap();
            StringBuilder inside = new StringBuilder();
            char[] charArry = eachValue.toCharArray();

            for(char c : charArry)
            {
                map.merge(c,1,Integer::sum);
            }

            for ( Map.Entry<Character, Integer> entry : map.entrySet())
            {
                if(entry.getValue() == 1)
                {
                    inside.append(entry.getKey());
                }
            }

            sb.append(inside.reverse()).append(" ");


        }

        System.out.println(sb.toString());

        int[] input2 = {3,5,7,1,0,3};

        // Remove Duplicate and Sort

        Set<Integer> sortANdRemoveDuplicate = new TreeSet<>();

        Arrays.stream(input2).forEach( eachValue -> sortANdRemoveDuplicate.add(eachValue));

        System.out.println(sortANdRemoveDuplicate);

        Arrays.sort(input2);

        System.out.println(Arrays.toString(input2));

    }
}
