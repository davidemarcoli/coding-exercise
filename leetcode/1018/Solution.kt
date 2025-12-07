class Solution {
    fun prefixesDivBy5(nums: IntArray): List<Boolean> {
        var currentRemainder = 0;
        return nums.map { num ->
            currentRemainder = (currentRemainder * 2 + num) % 5
            currentRemainder  == 0
        };
    }
}