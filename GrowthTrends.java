import java.util.Arrays;
/**
 * Write a description of class squaredGrowth here.
 *
 * @author (your name)
 * @version (a version number or a date)
 */
public class GrowthTrends
{
    public static int[] squaredGrowth(int[] growthPercentages){
        
        int n = growthPercentages.length;
        int[] result = new int[n];
        int left = 0;
        int right = n - 1;
        int position = n - 1;
        
        while (left <= right) {
            int leftSquare = growthPercentages[left] * growthPercentages[left];
            int rightSquare = growthPercentages[right] * growthPercentages[right];
            
            if(leftSquare > rightSquare){
                result[position] = leftSquare;
                left++;
            }
            else{
                result[position] = rightSquare;
                right--;
            }
            position--;
        }
        
        return result;
    }
    /**
     *  Squaring -> O(1)
     *  Comparison -> O(1)
     *  Assignment -> O(1)
     *  Pointer update -> O(1)
     *  
     *Time:   O(n) 
     * 
     *Space:  O(n)
     */
    public static void main(String[] args){
        int[] example1 = {-5, -2, 0, 3, 10};
        int[] example2 = {-8, -3, 2, 4, 12};
        //System.out.println(Arrays.toString(squaredGrowth(example1)));
        System.out.println(Arrays.toString(squaredGrowth(example2)));

    }
    
}