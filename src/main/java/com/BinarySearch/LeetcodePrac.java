package com.BinarySearch;

import java.util.*;

public class LeetcodePrac {
    public static void main(String[] args) {
        int[] nums1 = new int[]{1, 2, 3};
        int[] nums2 = new int[]{2, 4};
         System.out.println(getCommon(nums1,nums2));
    }


    public static int findMin(int[] nums) {
        int miniLen = nums[0];
        // O(N) times
        for (int i = 1; i < nums.length; i++) {
            miniLen = Math.min(miniLen, nums[i]);
        }
        return miniLen;
    }

    public static int findMinOpt(int[] nums) {
        int start = 0, end = nums.length - 1;
        // TC : O(log N) , SC : O(1)
        while (start < end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] < nums[end]) {
                end = mid;
            } else if (nums[mid] > nums[end]) {
                start = mid + 1;
            }
        }
        return nums[start];
    }

    public int search(int[] nums, int target) {
        int start = 0, end = nums.length - 1;
        // TC: O(log N)  SC : O(1)
        while (start <= end) {
            int mid = start + (end - start) / 2;

            if (nums[mid] == target) {
                return mid;
            }

            // Left half is sorted
            if (nums[start] <= nums[mid]) {

                // Check whether target lies in the left half
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            }

            // Right half is sorted
            else {

                // Check whether target lies in the right half
                if (target > nums[mid] && target <= nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }

        return -1;
    }

    public static boolean searchOpt1(int[] nums, int target) {
        int start = 0, end = nums.length - 1;

        // TC: O(log N)  SC : O(1)
        while (start <= end) {
            int mid = start + (end - start) / 2;
            if (nums[mid] == target) {
                return true;
            }

            // skipping the duplicates
            if (nums[mid] == nums[start] && nums[mid] == nums[end]) {
                start++;
                end--;
                continue;
            }

            if (nums[start] <= nums[mid]) {
                if (target >= nums[start] && target < nums[mid]) {
                    end = mid - 1;
                } else {
                    start = mid + 1;
                }
            } else {
                if (target > nums[mid] && target <= nums[end]) {
                    start = mid + 1;
                } else {
                    end = mid - 1;
                }
            }
        }
        return false;
    }

    public static int findDuplicate(int[] nums) {
        //TC : O(n^2) , SC : O(1)
        for (int i = 0; i < nums.length - 1; i++) {
            for (int j = i + 1; j < nums.length; j++) {
                if (nums[i] == nums[j]) {
                    return nums[i];
                }
            }
        }
        return -1;
    }

    public static int findDuplicateOpt(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int i = 0; i < nums.length; i++) {
            if (!set.add(nums[i])) {
                return nums[i];
            }
        }
        return -1;
    }

    public static int findPeakElement(int[] nums) {
        int peak = 0;
        if (nums.length == 1) {
            return 0;
        }
        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                if (nums[i] > nums[i + 1]) {
                    peak = i;
                    break;
                }
            } else if (i == nums.length - 1) {
                if (nums[i] > nums[i - 1]) {
                    peak = i;
                    break;
                }
            } else {
                if (nums[i] > nums[i + 1] && nums[i] > nums[i - 1]) {
                    peak = i;
                    break;
                }
            }

        }
        return peak;
    }

    public static int arrangeCoins(int n) {
        int completedRows = 0;
        int available = n;
        // TC : O(N) SC: O(1)
        for (int i = 1; i <= n; i++) {
            int reqCoins = 0;
            reqCoins += i;
            if (reqCoins <= available) {
                completedRows++;
                available = available - reqCoins;
            } else {
                return completedRows;
            }
        }
        return completedRows;
    }

    public static int lengthOfLIS(int[] nums) {
        int maxLen = 0;
        for (int i = 0; i < nums.length; i++) {
            int currLen = 1;
            for (int j = 0; j < nums.length - 1; j++) {
                if (nums[j + 1] > nums[j]) {
                    currLen++;
                }
            }
            maxLen = Math.max(maxLen, currLen);
        }
        return maxLen;
    }

    public static char nextGreatestLetter(char[] letters, char target) {
        char closetChar = letters[0];
        boolean isValid = false;
        //TC: O(N),   SC: O(1)
        for (int i = 0; i < letters.length; i++) {
            if(letters[i] > target){
            if (letters[i] < closetChar || !isValid) {
                closetChar = letters[i];
                isValid = true;
            }

        }
        }
        return closetChar;

    }

    public static char nextGreatestLetterOpt(char[] letters, char target) {
        int left = 0;
        int right = letters.length - 1;

        // TC: O(log N), SC: O(1)
        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (letters[mid] > target) {
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }
        return left < letters.length ? letters[left] : letters[0];
    }

    public static int[] fairCandySwap(int[] aliceSizes, int[] bobSizes) {
    int aliceTotal = 0, bobTotal = 0;
    //TC : O(N)
        for (int aliceSize : aliceSizes) {
            aliceTotal += aliceSize;
        }
        for(int bobSize : bobSizes){
            bobTotal+=bobSize;
        }
        int diff = (aliceTotal - bobTotal)/2;
        //TC : O(N*M) , SC :O(1)
        for (int i = 0; i < aliceSizes.length; i++) {
            for (int j = 0; j <bobSizes.length ; j++) {
                if(aliceSizes[i] - bobSizes[j] == diff){
                    return new int[]{aliceSizes[i],bobSizes[j]};
                }
            }
        }
        return  new int[]{-1,-1};
    }

    public static boolean searchMatrix(int[][] matrix, int target) {
        // TC: O(M * N) , SC: O(1)
        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix.length; j++) {
                if(matrix[i][j] == target){
                    return true;
                }
            }
        }
        return false;
    }

    // Q : 74 Leetcode
    public static boolean searchMatrixOpt(int[][] matrix, int target) {
      int left = 0 ;
      int col = matrix[0].length; // M
      int ro = matrix.length;// N
      int right = col*ro -1;
      //TC: log(m * n) , SC : O(1)
      while(left <= right){
          int mid = left + (right - left)/2 ;
          int rows = mid/col;
          int column = mid%col;

          if(matrix[rows][column] == target){
              return true;
          }
          else if(matrix[rows][column] > target){
              right = mid-1;
          }
          else{
              left = mid +1;
          }

      }
 return false;
}

    public static List<Integer> targetIndices(int[] nums, int target) {
        //TC : nlog(n) SC : O(1)
        Arrays.sort(nums);
        List<Integer> l1 = new ArrayList<>();
        for(int i = 0; i < nums.length; i++) {
            if(nums[i] == target){
                l1.add(i);
            }
        }
        return l1;
    }

    public static int[] kWeakestRows(int[][] mat, int k) {
    int [] arr = new int [mat.length];
    int [] arr1 = new int [k];
        int index = 0;
        for (int i = 0; i <mat.length ; i++) {
           int strength = 0;
            for (int j = 0; j < mat[i].length; j++) {
                if(mat[i][j] == 1){
                    strength++;
                }
            }
            arr[index++] = strength;
        }
        Arrays.sort(arr);
        int ind  =0 ;
        for (int i = 0; i < k; i++) {
            arr1[ind++] = i;
        }
        return arr1;
    }

    public static boolean checkIfExist(int[] arr) {
        //TC: O(N^2) SC: O(1)
        for (int i = 0; i < arr.length; i++) {
            int val = 2*arr[i];
            for (int j = 0; j < i; j++) {
                if(arr[j]==val){
                    return true;
                }
            }
            for (int k = i+1; k < arr.length; k++) {
                if(arr[k] == val){
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean checkIfExistOpt(int[] arr) {

        Set<Integer> s = new HashSet<>();
        //TC: O(N) SC: O(1)
        for (int num : arr) {
            if (s.contains(2 * num) || (num % 2 == 0 && s.contains(num / 2))) {
                return true;
            }
            s.add(num);
        }
        return false;
    }

    public static int findFinalValue(int[] nums, int original) {
        //TC: O(N)  => 3 O(N)
    Set<Integer> s = new HashSet<>();
    int org = original;
        //TC: O(N)
        for (int num : nums) {
            s.add(num);
        }
        //TC: O(N)
        for (int num : nums) {
            if (s.contains(org)) {
                org = 2 * org;
            }
        }
        return org;
    }

    public static int countNegatives(int[][] grid) {
    int m = grid.length;
    int count =0;
        //TC: O(N) , SC:O(1)
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < grid[i].length; j++) {
                if(grid[i][j] <0){
                    count++;
                }
            }
        }
        return count;
    }

    public static int countNegativesOpt(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int row = 0;
        int col = n - 1;
        int count = 0;
        while (row < m && col >= 0) {
            if (grid[row][col] < 0) {
                count += m - row;
                col--;
            } else {
                row++;
            }
        }
        return count;
    }

    public static int maximumCount(int[] nums) {
    int pos =0, neg =0;
    //TC: O(N)    SC: O(1)
    for(int num : nums){
        if(num > 0){
            pos++;
        }
        else if(num <0){
            neg++;
        }
        else{
            continue;
        }
    }
    return Math.max(pos,neg);
    }

    public static int maximumCountOpt(int[] nums) {
        int pos =0, neg =0;
        int n = nums.length;
        int start = 0 ,end = nums.length-1;
        while(start <= end){
            int mid = start+ (end-start)/2;
            if(nums[mid] <= 0){
                start = mid+1;
            }
            else {
                end = mid-1;
            }
        }
        neg = start;
        pos = n - 3;
        return Math.max(neg,pos);
}


        public static int countSubarrays(int[] nums) {
            int count =0 ;
            for(int i =0 ; i<nums.length; i++){
                boolean isVisited = false;
                for(int j = i+1; j<nums.length; j++){
                    if(isVisited){
                        break;
                    }
                    if(nums[i] == nums[j]){
                        count++;
                        isVisited = true;
                    }
                }
            }
            return count;
        }

    public static int minSubArrayLen(int target, int[] nums) {
        int miniLen = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            int sum = 0;
            int cuurLen = 0;
            for (int j = i; j <nums.length ; j++) {
                sum+=nums[j];
                if(sum >= target){
                    cuurLen = j-i+1;
                    miniLen = Math.min(cuurLen,miniLen);
                    break;
                }
            }
        }
        return miniLen;
    }

    public static int minSubArrayLenOpt(int target, int[] nums) {
        int sum = 0;
        int l = 0;
        int miniLength = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            while (sum >= target) {
                miniLength = Math.min(miniLength, i - l + 1);
                sum -= nums[l];
                l++;
            }
        }
        return miniLength == Integer.MAX_VALUE ? 0 : miniLength;
    }

    // Overall  TC : O(N+k) , SC : O(N)
    public static int findKthPositive(int[] arr, int k) {
        // TC : O(N) , SC : O(N)
        HashSet<Integer> set = new HashSet<>();
        // TC : O(N)
        for(int num : arr){
        set.add(num);
        }
        int num = 1;
        int missingNum  = 0;
        int count = 0;
        // TC : O(K)
        while(count < k ){
            if(!set.contains(num)){
                missingNum = num;
                count++;
            }
            num++;
        }
        return missingNum;
    }

    public static long minimalKSum(int[] nums, int k) {
    long sum = 0 ;
    int num = 1, count = 0 ;
    // TC : O(N) , SC : O(N)
    HashSet<Integer> set  = new HashSet<>();
    for(int i : nums){
        set.add(i);
    }
        // TC : O(K)
    while(count<k){
       if(!set.contains(num)){
           sum+=num;
           count++;
       }
       num++;
    }
    return sum;
    }

    public static int specialArray(int[] nums) {
        // TC : O(N)^2 , SC:O(N)
        for (int i = 1; i <= nums.length; i++) {
            int count = 0, x = i;
            for (int num : nums) {
                if (num >= x) {
                    count++;
                }
            }
            if (x == count) {
                return x;
            }
        }
        return -1;
    }

    public static int specialArrayOpt(int[] nums) {
        // TC : O(N)^2 , SC:O(N)
        Arrays.sort(nums);
        for (int i = 1; i <= nums.length; i++) {
        int s = 0;
        int e = nums.length-1;
        while(s<=e){
            int mid = s + (e-s)/2;
            if(nums[mid] >= i){
               e = mid -1;
            }else{
              s = mid+1;
            }
        }
        int count = nums.length-s;
        if(count == i){
            return i;
        }
        }
        return -1;
    }

    // TC : O(M+N) , SC:O(M)
    public static int getCommon(int[] nums1, int[] nums2) {
        // O(1)
        HashSet<Integer>set = new HashSet<>();
        // TC : O(M) , SC:O(M)
        for(int num : nums1){
        set.add(num);
    }
        // TC : O(N)
        for (int i = 0; i < nums2.length; i++) {
            if(set.contains(nums2[i])){
                return nums2[i];
            }
        }
        return -1;
    }

    // TC : O(M+N) , SC:O(1)
    public static int getCommonOpy(int[] nums1, int[] nums2) {
        int i = 0, j = 0;
        while (i < nums1.length && j < nums2.length) {
            if (nums1[i] == nums2[j]) {
                return nums1[i];
            }
            else if (nums1[i] < nums2[j]) {
                i++;
            }
            else {
                j++;
            }
        }

        return -1;
    }
}
