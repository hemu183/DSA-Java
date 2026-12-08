package com.Arrays;

import java.util.*;

import static java.lang.Math.*;

public class leetCode {
    public static void main(String[] args) {
        int[] nums = new int[]{5, 7, 7, 8, 8, 10};
        int target = 6;
        System.out.println(Arrays.toString(searchRange1(nums,target)));

    }

    public String longestCommonPrefix(String[] arr) {

        if (arr == null || arr.length == 0) {
            return " ";
        }
        int rightIndex = 0;
        for (int i = 0; i < arr[0].length(); i++) {
            char currentCharacter = arr[0].charAt(i);
            for (int j = 1; j < arr.length; j++) {
                if (i >= arr[j].length() || arr[j].charAt(i) != currentCharacter) {
                    return arr[0].substring(0, rightIndex);
                }
            }
            rightIndex++;
        }
        return arr[0].substring(0, rightIndex);

    }

    public static int removeElement(int[] nums, int val) {

        if (nums == null || nums.length == 0) {
            return 0;
        }

        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != val) {
                nums[index] = nums[i];
                index++;
            }
        }
        return index;
    }

    public static int searchInsert(int[] nums, int target) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == target || nums[i] > target) {
                return i;
            }
        }
        return nums.length;
    }

    public static int[] plusOne(int[] digits) {
        for (int i = digits.length - 1; i >= 0; i--) {
            if (digits[i] != 9) {
                digits[i] += 1;
                return digits;
            } else {
                digits[i] = 0;
            }
        }
        int[] result = new int[digits.length + 1];
        result[0] = 1;
        return result;
    }

    public static void merge(int[] nums1, int m, int[] nums2, int n) {
        int first = 0;
        int second = 0;
        int index = 0;
        int[] arr = new int[m + n];
        while (first < m && second < n) {
            if (nums1[first] <= nums2[second]) {
                arr[index++] = nums1[first++];
            } else {
                arr[index++] = nums2[second++];
            }
        }

        while (second < n) {
            arr[index++] = nums2[second++];
        }
        while (first < m) {
            arr[index++] = nums1[first++];
        }

        System.out.println(Arrays.toString(arr));

    }

    // TC && SC : o(n^2)
    public static List<List<Integer>> generate(int numRows) {
        List<List<Integer>> res = new ArrayList<>();
        for (int i = 0; i < numRows; i++) {
            List<Integer> row = new ArrayList<>();
            for (int j = 0; j <= i; j++) {
                if (j == 0 || j == i) {
                    row.add(1);
                } else {
                    int val = res.get(i - 1).get(j - 1) + res.get(i - 1).get(j);
                    row.add(val);
                }
            }
            res.add(row);
        }
        return res;
    }

    public static int singleNumberBrt(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int count = 0;
            boolean isVisited = false;
            for (int j = 0; j < i; j++) {
                if (nums[i] == nums[j]) {
                    isVisited = true;
                }
            }
            if (isVisited) {
                continue;
            }
            for (int k = i + 1; k < nums.length; k++) {
                if (nums[i] == nums[k]) {
                    count++;
                }
            }
            if (count == 0) {
                return nums[i];
            }
        }
        return -1;
    }

    public static int singleNumberOpt(int[] nums) {
        int res = 0;
        for (int i = 0; i < nums.length; i++) {
            res ^= nums[i];
        }
        return res;
    }

    public static int majorityElement(int[] nums) {
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (int i = 0; i < nums.length; i++) {
            if (map.get(nums[i]) > nums.length / 2) {
                return nums[i];
            }
        }
        return -1;
    }

    // Brute force , tc :o(n^2)
    public static boolean containsDuplicateBrt(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int count = 1;
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    count++;
                }
            }
            if (count >= 2) {
                return true;
            }
        }
        return false;
    }

    public static boolean containsDuplicate(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (set.contains(nums[i])) {
                return true;
            }
            set.add(nums[i]);
        }
        return false;
    }

    //Brute Force , TC:o(n^2)
    public static boolean containsNearbyDuplicateBrt(int[] nums, int k) {
        for (int i = 0; i < nums.length; i++) {
            for (int j = 0; j < nums.length; j++) {
                if (nums[i] == nums[j] && abs(i - j) <= k && i != j) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean containsNearbyDuplicateBtr(int[] nums, int k) {

        for (int i = 0; i < nums.length; i++) {

            for (int j = 0; j < i + k && j < nums.length; j++) {

                if (nums[i] == nums[j] && abs(i - j) <= k && i != j) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean containsNearbyDuplicate(int[] nums, int k) {

        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (!map.containsKey(nums[i])) {
                map.put(nums[i], i);
            } else {
                int pastIndex = map.get(nums[i]);
                if (abs(pastIndex - i) <= k) {
                    return true;
                } else {
                    map.put(nums[i], i);
                }
            }
        }
        return false;
    }

    public static List<String> summaryRanges(int[] nums) {
        List<String> result = new ArrayList<>();
        int start = 0;
        for (int i = 1; i <= nums.length; i++) {
            if (i == nums.length || nums[i] - nums[i - 1] != 1) {
                if (start == i - 1) {
                    result.add(String.valueOf(nums[start]));
                } else {
                    result.add(nums[start] + "->" + nums[i - 1]);
                }
                start = i;

            }
        }
        return result;
    }

    public static void moveZeroes(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                continue;
            }
            for (int j = 1; j < nums.length; j++) {
                int temp = nums[j - 1];
                nums[j - 1] = nums[j];
                nums[j] = temp;
            }
        }
    }

    public static int pivotIndexBrt(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int leftSum = 0, rightSum = 0;

            for (int j = 0; j < i; j++) {
                leftSum += nums[j];
            }

            for (int k = nums.length - 1; k > i; k--) {
                rightSum += nums[k];
            }

            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }

    public static int minStartValue(int[] nums) {
        for (int startValue = 1; ; startValue++) {
            int sum = startValue;
            boolean valid = true;
            for (int i = 0; i < nums.length; i++) {
                sum += nums[i];
                if (sum < 1) {
                    valid = false;
                    break;
                }
            }
            if (valid) {
                return startValue;
            }
        }
    }

    public static int maxScoreBrt(String s) {
        int maxScore = 0;
        for (int i = 1; i < s.length(); i++) {
            String left = s.substring(0, i);
            String right = s.substring(i);
            int count0 = 0;
            int count1 = 0;
            for (int j = 0; j < left.length(); j++) {
                if (left.charAt(j) == '0') {
                    count0++;
                }
            }
            for (int k = 0; k < right.length(); k++) {
                if (right.charAt(k) == '1') {
                    count1++;
                }
            }
            int score = count1 + count0;
            if (score > maxScore) {
                maxScore = score;
            }
        }
        return maxScore;
    }

    public int[] runningSum(int[] nums) {
        int[] arr = new int[nums.length];
        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            arr[i] = sum;
        }
        return arr;
    }

    public static int sumOddLengthSubarrays(int[] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            for (int j = i; j < arr.length; j++) {
                if ((j - i + 1) % 2 != 0) {
                    for (int k = i; k <= j; k++) {
                        sum += arr[k];
                    }
                }

            }
        }
        return sum;
    }

    public static int largestAltitude(int[] gain) {
        int prevAltitude = 0, highestAltitude = 0;
        for (int i = 0; i < gain.length; i++) {
            int currAltitude = prevAltitude + gain[i];
            prevAltitude = currAltitude;
            if (currAltitude > highestAltitude) {
                highestAltitude = currAltitude;
            }
        }
        return highestAltitude;
    }

    public static int findMiddleIndexBrt(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int leftSum = 0, rightSum = 0;

            for (int j = 0; j < i; j++) {
                leftSum += nums[j];
            }

            for (int k = nums.length - 1; k > i; k--) {
                rightSum += nums[k];
            }

            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }

    public static int[] answerQueries(int[] nums, int[] queries) {
        int[] arr = new int[queries.length];
        for (int i = 0; i < nums.length; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] > nums[j]) {
                    int temp = nums[i];
                    nums[i] = nums[j];
                    nums[j] = temp;
                }
            }
        }
        for (int i = 0; i < queries.length; i++) {
            int size = 0;
            for (int j = 0; j < nums.length; j++) {
                int sum = 0;
                for (int k = j; k < nums.length; k++) {
                    sum += nums[k];
                    size++;
                    if (sum > queries[i]) {
                        break;
                    }
                }

            }
            arr[i] = size;

        }
        return arr;
    }

    public static int pivotIntegerBrt(int n) {
        for (int i = 1; i <= n; i++) {
            int leftSum = 0, rightSum = 0;

            for (int j = 1; j <= i; j++) {
                leftSum += j;
            }

            for (int k = i; k <= n; k++) {
                rightSum += k;
            }

            if (leftSum == rightSum) {
                return i;
            }
        }
        return -1;
    }

    public static int pivotInteger(int n) {
        int leftSum = 0;
        int total = n * (n + 1) / 2;
        for (int j = 1; j <= n; j++) {
            leftSum += j;
            int rightSum = total - leftSum + j;
            if (leftSum == rightSum) {
                return j;
            }
        }
        return -1;
    }

    public static int[] leftRightDifferenceBrt(int[] nums) {
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int leftSum = 0, rightSum = 0;
            for (int j = 0; j < i; j++) {
                leftSum += nums[j];
            }
            for (int k = i + 1; k < nums.length; k++) {
                rightSum += nums[k];
            }
            res[i] = Math.abs(leftSum - rightSum);
        }
        return res;
    }

    public static int[] leftRightDifference(int[] nums) {
        int[] res = new int[nums.length];
        int total = 0, leftSum = 0, rightSum = 0;
        for (int i = 0; i < nums.length; i++) {
            total += nums[i];
        }
        for (int j = 0; j < nums.length; j++) {
            rightSum = total - leftSum - nums[j];
            res[j] = Math.abs(leftSum - rightSum);
            leftSum += nums[j];
        }
        return res;
    }

    public static int minSubArrayLenBrt(int target, int[] nums) {
        int miniLength = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0, len = Integer.MAX_VALUE;
            for (int j = i; j < nums.length; j++) {
                sum += nums[j];
                if (sum >= target) {
                    len = j - i + 1;
                }
                if (len < miniLength) {
                    miniLength = len;
                    break;
                }
            }
        }
        return miniLength == Integer.MAX_VALUE ? 0 : miniLength;
    }

    public static int[] productExceptSelf(int[] nums) {
        int[] res = new int[nums.length];
        for (int i = 0; i < nums.length; i++) {
            int product = 1;
            for (int j = 0; j < nums.length; j++) {
                if (i == j) {
                    continue;
                }
                product *= nums[j];
            }
            res[i] = product;
        }
        return res;
    }

    public static long maximumTripletValueBrt(int[] nums) {
        long maxTripletValue = 0;
        for (int i = 0; i < nums.length; i++) {
            long val = 0;
            for (int j = i + 1; j < nums.length; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    val = (nums[i] - (long) nums[j]) * nums[k];
                    maxTripletValue = Math.max(maxTripletValue, val);
                }
            }
        }
        return maxTripletValue;
    }

    public static int returnToBoundaryCount(int[] nums) {
        int totalSteps = 0, boundaryCrossed = 0, l = 0, r = 0;
        ;
        for (int i = 0; i < nums.length; i++) {

            if (nums[i] < 0) {
                l += nums[i];
            } else if (nums[i] > 0) {
                r += nums[i];
            }
            totalSteps = r + l;
            if (totalSteps == 0) {
                boundaryCrossed += 1;
            }
        }
        return boundaryCrossed;
    }

    public static boolean checkSubarraySum(int[] nums, int k) {
        int sum = 0, len = nums.length;
        for (int num : nums) {
            sum += num;
        }

        for (int i = 0; i < nums.length; i++) {
            sum -= nums[i];
            len--;
            if (sum % k == 0 && len >= 2) {
                return true;
            }
        }
        return false;
    }

    public static List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {
                    if (nums[i] + nums[j] + nums[k] == 0 && i != j && i != k && j != k) {
                        List<Integer> l1 = new ArrayList<>();
                        l1.add(nums[i]);
                        l1.add(nums[j]);
                        l1.add(nums[k]);
                        Collections.sort(l1);
                        if (!set.contains(l1)) {
                            list.add(l1);
                            set.add(l1);
                        }
                    }

                }

            }
        }
        return list;
    }

    public static List<List<Integer>> threeSumOpt(int[] nums) {
        List<List<Integer>> list = new ArrayList<>();
        HashSet<List<Integer>> set = new HashSet<>();
        Arrays.sort(nums);

        for (int i = 0; i < nums.length - 2; i++) {

            int left = i + 1;
            int right = nums.length - 1;

            while (left < right) {

                int sum = nums[i] + nums[left] + nums[right];

                if (sum == 0) {
                    List<Integer> l1 = new ArrayList<>();
                    l1.add(nums[i]);
                    l1.add(nums[left]);
                    l1.add(nums[right]);
                    Collections.sort(l1);
                    if (!set.contains(l1)) {
                        list.add(l1);
                        set.add(l1);
                    }

                    left++;
                    right--;
                } else if (sum < 0) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return list;
    }

    public static int thirdMax(int[] nums) {
        int a = Integer.MIN_VALUE, b = Integer.MIN_VALUE, c = Integer.MIN_VALUE;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != a && nums[i] != b && nums[i] != c){
            if (nums[i] > a) {
                c = b;
                b = a;
                a = nums[i];
            } else if (nums[i] < a && nums[i] > b) {
                c = b;
                b = nums[i];
            } else if (nums[i] > c) {
                c = nums[i];
            }
        }}

        if (c != 0) {
            return c;
        } else {
            return a;
        }
    }

    public static List<Integer> findDisappearedNumbers(int[] nums) {
    List<Integer> l1 = new ArrayList<>();
    Set<Integer> set = new HashSet<>();
        for (int i = 0; i <nums.length; i++) {
            set.add(nums[i]);

        }
        for (int i = 1; i <= nums.length; i++) {
            if(!set.contains(i)){
              l1.add(i);
            }
        }
        return l1;
        }

    public static int[] searchRange(int[] nums, int target) {
    int l = 0, r = nums.length-1,index =0;
    int [] arr = new int[nums.length];
    boolean[] b = new boolean[nums.length];
    boolean leftFound = false, rightFound = false;
    while(l<r){
    if(nums[l] == target && nums[r] !=target ){
        arr[index++] = l;
        b[l] = true;
        r--;
        leftFound =true;
    }
    else if(nums[l] != target && nums[r] ==target){
        arr[index++] = r;
        l++;
        r--;
        rightFound =true;
    } else if(nums[l] == target && nums[r] ==target) {
        arr[index++] = l;
        arr[index] = r;
        leftFound = true;
        rightFound =true;
        break;
    }
    else{
        l++;
        r--;
    }

}
    if(leftFound && rightFound){
        arr[index++] =-1;
        arr[index] =-1;
    }
    return arr;
        }


    public static int findMaxConsecutiveOnes(int[] nums) {
    int maxNumber = 0,currMax = 0;
        for (int i = 0; i < nums.length; i++) {
            if(nums[i] != 0){
                currMax++;
            }
            else if(nums[i] < 0 ){
                if(currMax>maxNumber){
                    maxNumber =currMax;
                    currMax =0;
                }
            }
            else{
                if(currMax>maxNumber){
                    maxNumber =currMax;
                }
                currMax =0;
            }
        }
        if(currMax > maxNumber){
            maxNumber =currMax;
        }
        return maxNumber;
    }

    public static int findPoisonedDuration(int[] timeSeries, int duration) {
        HashSet<Integer> set =new HashSet<>();
        for (int i = 0; i < timeSeries.length; i++) {
            int total = timeSeries[i] + duration -1;
            for (int j = timeSeries[i]; j <=total ; j++) {
                set.add(j);
            }
        }
        return set.size();
    }


    public static int maxPower(String s) {
        int power = 1;

        for (int i = 0; i < s.length(); i++) {

            for (int j = i + 1; j < s.length(); j++) {
                if (s.charAt(i) != s.charAt(j)) {
                    break;
                }

                int currPower = j - i + 1;
                power = Math.max(power, currPower);
            }
        }

        return power;
    }

    public static int maxAscendingSum(int[] nums) {
        int maxSum =nums[0], currSum = nums[0] ;
        for(int i=0; i< nums.length-1; i++){
            if(nums[i] >= nums[i+1]){
                maxSum = Math.max(currSum,maxSum);
                currSum = nums[i+1];
            }
            else{
                currSum+=nums[i+1];
            }
        }
        maxSum = Math.max(currSum,maxSum);
        return maxSum;
    }


    public static int findTheLongestBalancedSubstring(String s) {
        char[] arr = s.toCharArray();
        int maxLength = 0;

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j <= arr.length; j++) {

                int ones = 0, zeroes = 0;
                boolean isFound = false, isBalanced = true;

                for (int k = i; k < j; k++) {

                    if (arr[k] == '0') {
                        if (isFound) {
                            isBalanced = false;
                            break;
                        } else {
                            zeroes++;
                        }
                    }
                    else if (arr[k] == '1') {
                        ones++;
                        isFound = true;
                    }
                }

                if (isBalanced && ones == zeroes) {
                    int currLength = j - i;
                    maxLength = Math.max(currLength, maxLength);
                }
            }
        }

        return maxLength;
    }

    public static String[] findWords(String[] words) {

        String row1 = "qwertyuiop";
        String row2 = "asdfghjkl";
        String row3 = "zxcvbnm";

        String[] result = new String[words.length];
        int count = 0;

        for (int i = 0; i < words.length; i++) {

            String word = words[i].toLowerCase();

            int firstRow = 0;

            char first = word.charAt(0);

            if (row1.contains(String.valueOf(first))) {
                firstRow = 1;
            }
            else if (row2.contains(String.valueOf(first))) {
                firstRow = 2;
            }
            else {
                firstRow = 3;
            }

            boolean isValid = true;

            for (int j = 0; j < word.length(); j++) {

                char ch = word.charAt(j);

                int currentRow = 0;

                if (row1.contains(String.valueOf(ch))) {
                    currentRow = 1;
                }
                else if (row2.contains(String.valueOf(ch))) {
                    currentRow = 2;
                }
                else {
                    currentRow = 3;
                }

                if (firstRow != currentRow) {
                    isValid = false;
                    break;
                }
            }

            if (isValid) {
                result[count] = words[i];
                count++;
            }
        }

        return java.util.Arrays.copyOf(result, count);
    }

    public  static String[] findRelativeRanks(int[] score) {
        HashMap<Integer,Integer>  map = new HashMap<>();
    for(int i = 0;  i<score.length; i++){
    map.put(score[i],i);
    }
   Arrays.sort(score);
    String [] result = new String[score.length];
        for (int i = score.length-1; i>=0 ; i--) {
            int rank = score.length -i;
            int originalIndex = map.get(score[i]);
            if(rank ==1){
                result[originalIndex] = "Gold Medal";
            }
            else if (rank == 2) {
                result[originalIndex] = "Silver Medal";
            }
            else if (rank == 3) {
                result[originalIndex] = "Bronze Medal";
            }
            else{
                result[originalIndex] = String.valueOf(rank);
            }
        }
        return result;
}

    public static int arrayPairSum(int[] nums) {
    int sum =0;
    Arrays.sort(nums);
        for (int i = 0; i < nums.length-1; i++) {
            int a= nums[i];
            int b = nums[i+1];
            sum+=min(a,b);
            i+=1;
        }
        return sum;
    }

    public static int longestConsecutive(int[] nums) {
        HashSet<Integer> set = new HashSet<>();
        if (nums.length == 0) return 0;
        for (int num : nums) {
            set.add(num);
        }
        int maxLen = 1;
        for (int i = 0; i < nums.length; i++) {
            if(set.contains(nums[i] -1)){
                continue;
            }
            int currLen = 1;
            for (int j = 1; j <=nums.length ; j++) {
                if(!set.contains(nums[i]+j)){
                    maxLen = Math.max(currLen,maxLen);
                    break;
                }
                else{
                    currLen++;
                }
                maxLen = Math.max(currLen,maxLen);
            }

        }

        return maxLen;
    }

    public static long[] sumOfThree(long num) {
        long [] result = new long[3];
    long start = num/3;
    start-=1;
    long end = start+3,sum = 0;
    int index = 0;
        for (long i = start; i < end; i++) {
           sum+=i;
        }
        if(sum<num || sum >num){
            return new long[0];
        }
        for (long i = start; i <end ; i++) {
            result[index++] = i;
        }
        return result;
    }

    public static int maxConsecutive(int bottom, int top, int[] special) {
    int maxConseFloors = 0;
    int currConsec = 0;
    HashSet<Integer> set = new HashSet<>();
        for (int j : special) {
            set.add(j);
        }
        for (int i = bottom; i <=top ; i++) {
            if(set.contains(i)){
                maxConseFloors = Math.max(maxConseFloors,currConsec);
                currConsec = 0;

            }
            else {
                currConsec++;
            }
        }
        maxConseFloors = Math.max(maxConseFloors,currConsec);
        return maxConseFloors;
    }

    public static int maxConsecutiveOpt(int bottom, int top, int[] special) {
        Arrays.sort(special);
        int max1 = special[0] - bottom;
        for (int i = 1; i <special.length ; i++) {
            int gap = special[i] - special[i-1] - 1;
            max1 = Math.max(max1,gap);
        }
        int lastGap = top - special[special.length-1];
        max1 = Math.max(max1, lastGap);
        return max1;
    }

    public static int longestContinuousSubstring(String s) {
    int maxLength =0, curLen = 1;
        for (int i = 0; i < s.length()-1; i++) {
            if(s.charAt(i+1) != s.charAt(i)+1){
                maxLength = Math.max(maxLength,curLen);
                curLen = 1;

            }
            else{
                curLen++;
            }
        }
        maxLength = Math.max(maxLength,curLen);
        return maxLength;

    }

    public static int[] searchRange1(int[] nums, int target) {
    int[] arr = new int[2];
    int l = 0, r = nums.length-1,index = 0;
    boolean isFound = false;
    while(l<=r){
        if(nums[l] != target && nums[r] != target){
            l++;
            r--;
        }
        else if(nums[l] == target && nums[r] == target) {
            arr[index++] = l ;
            arr[index] = r;
            isFound = true;
            break;
        }
        else if(nums[l] != target && nums[r] == target){
            l++;
        }
        else{
            r--;
        }
    }
    if(!isFound){
        return new int[]{-1,-1};
    }
    return arr;
    }


}
