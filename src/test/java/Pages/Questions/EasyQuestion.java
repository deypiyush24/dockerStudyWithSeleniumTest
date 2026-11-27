package Pages.Questions;

import java.util.HashMap;

public class EasyQuestion {


    /*
    1. Problem Statement Breakdown
Imagine you are given a pocket full of numbered cards (nums) and a specific target sum (target). Your goal is to find exactly two cards whose face values add up to that target, and return their positions (indices) in the array.

Input:

nums = [2, 7, 11, 15]

target = 9

Output:

[0, 1] (Because nums[0] + nums[1] == 2 + 7 == 9)
     */

    static void main() {

        int[] input = {2,7,6,11,15,4,5,3};
        intutiveWayButAlotofIteration(input);

    }

    private static void intutiveWayButAlotofIteration(int[] input) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int target =13;
        int counter = 1;

        for(int i = 0; i< input.length; i++)
        {
            for(int j = i+1; j< input.length; j++)
            {

                if(input[i]+ input[j]== target)
                {
                    map.put(input[i], input[j]);
                }

            }
        }

        System.out.println(map);
    }
}
