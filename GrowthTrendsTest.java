

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * The test class GrowthTrendsTest.
 *
 * @author  (your name)
 * @version (a version number or a date)
 */
public class GrowthTrendsTest
{
    // 3 normal test cases
    @Test
    public void testNormalCase1(){
        int[] input = {-5, -2, 0, 3, 10};
        int[] expected = {0, 4, 9, 25, 100};
        assertArrayEquals(expected, GrowthTrends.squaredGrowth(input));
        
    }
    @Test
    public void testNormalCase2(){
        int[] input = {-8, -3, 2, 4, 12};
        int[] expected = {4, 9, 16, 64, 144};
        assertArrayEquals(expected, GrowthTrends.squaredGrowth(input));
        
    }    
    @Test
    public void testNormalCase3(){
        int[] input = {1, 2, 3, 4, 5,};
        int[] expected = {1, 4, 9, 16, 25};
        assertArrayEquals(expected, GrowthTrends.squaredGrowth(input));
        
    }
    //3 edge test cases
    @Test
    public void testEmptyArray(){
        int[] input = {};
        int[] expected = {};
        assertArrayEquals(expected, GrowthTrends.squaredGrowth(input));
        
    }    
    @Test
    public void testOneNumber(){
        int[] input = {5};
        int[] expected = {25};
        assertArrayEquals(expected, GrowthTrends.squaredGrowth(input));
        
    }
    @Test
    public void testAllNegatives(){
        int[] input = {-1, -2, -3, -4, -5};
        int[] expected = {1, 4, 9, 16, 25};
        assertArrayEquals(expected, GrowthTrends.squaredGrowth(input));
        
    }    
}