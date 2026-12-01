class Solution {
    public int[] twoSum(int[] numbers, int target) {
        //if the sum is larger than the target we know we need to decrease
        //since this array is in a non decreasing order we can move our right side pointer
        //if the sum is smaller than the target we can move the left pointer
        //this will increase our sums value
        int p1 = 0;
        int p2 = numbers.length - 1;
        int sum = numbers[p1] + numbers[p2];
        while(sum != target) {
            if (sum < target) {
                p1++;
            }
            if(sum > target) {
                p2--;
            }
            sum = numbers[p1] + numbers[p2]; 
        }
        return new int[] {p1 + 1, p2+1}; 
    }
}
