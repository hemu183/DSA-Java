package com.DsaPatterns;

import com.Sorting.Sorting;

import java.util.*;


public class TwoPointers {
    public static void main(String[] args) {
        int[] g = new int[]{1, 2};
        int[] s = new int[]{1, 2, 3};
        System.out.println(findContentChildren(g,s));}

    //For every possible starting position, generate the possible substring(s) and compare with needle.
    public static int strStr(String haystack, String needle) {
        for (int i = 0; i <= haystack.length() - needle.length(); i++) {
            String s = haystack.substring(i, i + needle.length());
            if (s.equals(needle)) {
                return i;
            }
        }

        return -1;
    }

    public static boolean isPalindrome(String s) {
        String result = s.replaceAll("[^a-zA-Z0-9]", "");
        String r1 = result.toLowerCase();
        int j = result.length() - 1;
        for (int i = 0; i < r1.length(); i++) {
            if (r1.charAt(i) != r1.charAt(j) && i < j) {
                return false;
            } else {
                j--;
            }
        }
        return true;
    }

    public static String reverseVowels(String s) {
        ArrayList<Character> vowelList = new ArrayList<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) == 'a' || s.charAt(i) == 'e' || s.charAt(i) == 'i' || s.charAt(i) == 'o' || s.charAt(i) == 'u' || s.charAt(i) == 'A' || s.charAt(i) == 'E'
                    || s.charAt(i) == 'I' || s.charAt(i) == 'O' || s.charAt(i) == 'U') {
                vowelList.add(s.charAt(i));
            }
        }
        Collections.reverse(vowelList);
        StringBuilder st = new StringBuilder();
        int index = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != 'a' && s.charAt(i) != 'e' && s.charAt(i) != 'i' && s.charAt(i) != 'o' && s.charAt(i) != 'u' && s.charAt(i) != 'A' && s.charAt(i) != 'E'
                    && s.charAt(i) != 'I' && s.charAt(i) != 'O' && s.charAt(i) != 'U') {
                st.append(s.charAt(i));
            } else {
                st.append(vowelList.get(index));
                index++;
            }
        }
        return st.toString();
    }

    public String reverseVowelsOpt(String s) {
        char[] chars = s.toCharArray();

        int left = 0;
        int right = chars.length - 1;

        while (left < right) {
            if (!isVowel(chars[left])) {
                left++;
            } else if (!isVowel(chars[right])) {
                right--;
            } else {
                char temp = chars[left];
                chars[left] = chars[right];
                chars[right] = temp;

                left++;
                right--;
            }
        }

        return new String(chars);
    }

    private boolean isVowel(char c) {
        return "aeiouAEIOU".indexOf(c) != -1;
    }

    public static String reverseStr(String s, int k) {
        char[] arr = s.toCharArray();

        for (int i = 0; i < arr.length; i += 2 * k) {
            int left = i;
            int right = i + k - 1;

            if (right >= arr.length) {
                right = arr.length - 1;
            }

            while (left < right) {
                char temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;

                left++;
                right--;
            }
        }

        return new String(arr);
    }

    public static String reverseWords(String s) {
        char[] ch = s.toCharArray();
        int start = 0;

        for (int i = 0; i < ch.length; i++) {

            if (ch[i] == ' ' || i == ch.length - 1) {

                int left = start;
                int right;

                if (ch[i] == ' ') {
                    right = i - 1;
                } else {
                    right = i;
                }

                while (left < right) {
                    char temp = ch[left];
                    ch[left] = ch[right];
                    ch[right] = temp;

                    left++;
                    right--;
                }

                start = i + 1;
            }
        }
        return new String(ch);
    }

    public static boolean validPalindrome(String s) {
        String st = "";
        for (int i = 0; i < s.length(); i++) {
            for (int j = 0; j < i; j++) {
                st += s.charAt(j);
            }
            for (int k = i + 1; k < s.length(); k++) {
                st += s.charAt(k);
            }
            int left = 0, right = st.length() - 1;

            while (left < right) {
                if (st.charAt(left) == st.charAt(right)) {
                    break;
                }
                left++;
                right++;
            }
            return true;
        }
        return false;
    }

    public static int[] twoSum(int[] numbers, int target) {
        int[] arr = new int[2];
        int index = 0;
        for (int i = 0; i < numbers.length - 1; i++) {
            for (int j = i + 1; j < numbers.length; j++) {
                if (numbers[i] + numbers[j] == target) {
                    arr[index] = i + 1;
                    index++;
                    arr[index] = j + 1;
                }
            }
        }
        return arr;
    }

    public static int[] twoSumOpt(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;
        while (l < r) {
            if (numbers[l] + numbers[r] == target) {
                return new int[]{l + 1, r + 1};
            } else if (numbers[l] + numbers[r] < target) {
                l++;
            } else if (numbers[l] + numbers[r] > target) {
                r--;
            }
        }
        return new int[]{};
    }

    public int[] sortedSquares(int[] nums) {
        int[] arr = new int[nums.length];
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            int x = nums[i] * nums[i];
            arr[index] = x;
            index++;
        }
        Arrays.sort(arr);
        return arr;
    }

    public int[] sortedSquaresOpt(int[] nums) {
        int[] arr = new int[nums.length];
        int n = nums.length;
        int left = 0;
        int right = n - 1, index = n - 1;
        while (left <= right) {
            int leftSquare = nums[left] * nums[left];
            int rightSquare = nums[right] * nums[right];
            if (leftSquare > rightSquare) {
                arr[index] = leftSquare;
                left++;
            } else {
                arr[index] = rightSquare;
                right--;
            }

            index--;
        }

        return arr;
    }

    public static int maxArea(int[] height) {
        int maxWater = 0;
        for (int i = 0; i < height.length - 1; i++) {
            int waterCapacity = 0;
            for (int j = 0; j < height.length; j++) {
                int w = Math.abs(i - j);
                int h = Math.min(height[i], height[j]);
                waterCapacity = w * h;

                if (waterCapacity > maxWater) {
                    maxWater = waterCapacity;
                }
            }
        }
        return maxWater;
    }


    public static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> set = new HashSet<>();

        for (int i = 0; i < nums.length - 2; i++) {
            for (int j = i + 1; j < nums.length - 1; j++) {
                for (int k = j + 1; k < nums.length; k++) {

                    if (nums[i] + nums[j] + nums[k] == 0) {
                        List<Integer> triplet = new ArrayList<>();

                        triplet.add(nums[i]);
                        triplet.add(nums[j]);
                        triplet.add(nums[k]);

                        Collections.sort(triplet);
                        set.add(triplet);
                    }
                }
            }
        }

        return new ArrayList<>(set);
    }

    public static void moveZeroes(int[] nums) {
        int index = 0;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] != 0) {
                nums[index] = nums[i];
                index++;
            }
        }
        for (int i = index; i < nums.length; i++) {
            nums[i] = 0;
        }
    }

    public static int[] shortestToChar(String s, char c) {
        char[] arr = s.toCharArray();
        int[] arr1 = new int[s.length()];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            int shortDistance = Integer.MAX_VALUE;
            for (int j = 0; j < i; j++) {
                if (arr[j] == c) {
                    int d = Math.abs(i - j);
                    if (d < shortDistance) {
                        shortDistance = d;
                    }
                }
            }
            for (int k = i; k < arr.length; k++) {
                if (arr[k] == c) {
                    int d = Math.abs(i - k);
                    if (d < shortDistance) {
                        shortDistance = d;
                    }
                }
            }
            arr1[index] = shortDistance;
            index++;
        }
        return arr1;
    }

    public static int[] minOperations(String boxes) {
        char[] arr = boxes.toCharArray();
        int[] arr1 = new int[boxes.length()];
        int index = 0;
        for (int i = 0; i < boxes.length(); i++) {
            int operations = 0;
            for (int k = 0; k < i; k++) {
                if (arr[k] == '1') {
                    int d = Math.abs(i - k);
                    operations += d;
                }
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] == '1') {
                    int d = Math.abs(i - j);
                    operations += d;
                }
            }
            arr1[index++] = operations;
        }
        return arr1;
    }

    public static boolean isSubsequence(String s, String t) {
        int j = 0;
        for (int i = 0; i < s.length(); i++) {
            boolean isPresent = false;
            for (; j < t.length(); j++) {
                if (s.charAt(i) == t.charAt(j)) {
                    isPresent = true;
                    j++;
                    break;
                }
            }
            if (!isPresent) {
                return false;
            }
        }
        return true;
    }

    public static int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        int count = 0;
        for (int i = 0; i < arr1.length; i++) {
            boolean isValid = true;
            for (int j = 0; j < arr2.length; j++) {
                int condition = Math.abs(arr1[i] - arr2[j]);
                if (condition <= d) {
                    isValid = false;
                }
            }
            if (isValid) {
                count++;
            }
        }
        return count;
    }

    public static int[] intersection(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length];
        int index = 0;
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (nums1[i] == nums2[j]) {
                    boolean isPresent = false;
                    for (int k = 0; k < index; k++) {
                        if (arr[k] == nums1[i]) {
                            isPresent = true;
                            break;
                        }
                    }
                    if (!isPresent) {
                        arr[index++] = nums1[i];
                    }
                    break;
                }
            }
        }
        return Arrays.copyOf(arr, index);
    }

    public static int[] intersectionOpt(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length];
        int index = 0;
        HashSet<Integer> set = new HashSet<>();
        for (int i = 0; i < nums2.length; i++) {
            set.add(nums2[i]);
        }
        for (int j = 0; j < nums1.length; j++) {
            if (set.contains(nums1[j])) {
                arr[index++] = nums1[j];
            }
        }
        return Arrays.copyOf(arr, index);
    }

    public static int[] intersect(int[] nums1, int[] nums2) {
        int[] arr = new int[nums1.length];
        boolean[] visited = new boolean[nums2.length];
        int index = 0;
        for (int i = 0; i < nums1.length; i++) {
            for (int j = 0; j < nums2.length; j++) {
                if (!visited[j] && nums1[i] == nums2[j]) {
                    arr[index++] = nums1[i];
                    visited[j] = true;
                    break;
                }
            }
        }
        return Arrays.copyOf(arr, index);
    }

    public static int[] intersectOpt(int[] nums1, int[] nums2) {
        int n = Math.min(nums1.length, nums2.length);
        int[] arr = new int[n];
        int index = 0;
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums1) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }
        for (int num : nums2) {
            if (map.getOrDefault(num, 0) > 0) {
                arr[index++] = num;
                map.put(num, map.getOrDefault(num, 0) - 1);
            }
        }
        return Arrays.copyOf(arr, index);
    }

    public static int findContentChildren1(int[] g, int[] s) {
        int maxCon = 0;
        boolean[] isContent = new boolean[g.length];
        boolean[] given = new boolean[s.length];
        for (int j = 0; j < s.length; j++) {
            for (int i = 0; i < g.length; i++) {
                if (s[j] >= g[i] && !isContent[i] && !given[j]) {
                    maxCon++;
                    isContent[i] = true;
                    given[j] = true;
                }
            }
        }
        return maxCon;

    }


    public static int countBinarySubstrings(String s) {

        int count = 0;

        // Generate all possible substrings
        for (int i = 0; i < s.length(); i++) {

            for (int j = i + 1; j <= s.length(); j++) {

                String s1 = s.substring(i, j);

                if (s1.length() < 2) {
                    continue;
                }

                int zeros = 0;
                int ones = 0;

                // Count zeros and ones
                for (int k = 0; k < s1.length(); k++) {

                    if (s1.charAt(k) == '0') {
                        zeros++;
                    } else if (s1.charAt(k) == '1') {
                        ones++;
                    }
                }

                // Check equal counts
                if (zeros != ones) {
                    continue;
                }

                // Check consecutive grouping
                char firstGroup = s1.charAt(0);

                boolean secondGroupStarted = false;
                boolean invalid = false;

                for (int k = 0; k < s1.length(); k++) {

                    if (s1.charAt(k) != firstGroup) {
                        secondGroupStarted = true;
                    } else if (secondGroupStarted) {
                        invalid = true;
                        break;
                    }
                }

                if (!invalid && secondGroupStarted) {
                    count++;
                }
            }
        }

        return count;
    }

    public static String reverseOnlyLetters(String s) {
        char[] arr = s.toCharArray();
        int left = 0;
        int right = arr.length - 1;
        while (left < right) {
            if (Character.isLetter(arr[left]) && Character.isLetter(arr[right])) {
                char c = arr[left];
                arr[left] = arr[right];
                arr[right] = c;
                left++;
                right--;
            } else if (!Character.isLetter(arr[left]) && !Character.isLetter(arr[right])) {
                left++;
                right--;
            } else if (!Character.isLetter(arr[left]) && Character.isLetter(arr[right])) {
                left++;
            } else {
                right--;
            }
        }
        return new String(arr);
    }

    public static int[][] flipAndInvertImage(int[][] image) {
        for (int i = 0; i < image.length; i++) {
            int left = 0;
            int right = image[i].length - 1;
            while (left < right) {
                int a = image[i][left];
                image[i][left] = image[i][right];
                image[i][right] = a;
                left++;
                right--;
            }
            for (int j = 0; j < image.length; j++) {
                if (image[i][j] == 1) {
                    image[i][j] = 0;
                } else {
                    image[i][j] = 1;

                }
            }
        }

        return image;
    }

    public static int[] diStringMatch(String s) {
        int arr[] = new int[s.length() + 1];
        int index = 0;
        for (int i = 0; i < arr.length; i++) {
            arr[i] = index;
            index++;
        }
        for (int i = 0; i < s.length(); i++) {
            for (int j = i; j < arr.length - 1; j++) {
                if (s.charAt(i) == 'D') {
                    int x = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = x;
                    break;
                } else {
                    break;
                }
            }
        }
        return arr;
    }

    public static boolean backspaceCompare(String s, String t) {
        Stack<Character> s1 = new Stack<>();
        Stack<Character> t1 = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != '#') {
                s1.push(s.charAt(i));
            } else {
                if (!s1.isEmpty()) {
                    s1.pop();
                }
            }
        }
        for (int i = 0; i < t.length(); i++) {
            if (t.charAt(i) != '#') {
                t1.push(t.charAt(i));
            } else {
                if (!t1.isEmpty()) {
                    t1.pop();
                }
            }
        }
        return s1.equals(t1);
}

    public static String reversePrefix(String s, int k) {
    char [] arr = s.toCharArray();
    int l = 0;
    int r = k-1;
    while(l<r){
    char x = arr[l];
    arr[l] = arr[r];
    arr[r] = x;
    l++;
    r--;

}
    return new String(arr);
}

    public static int numRescueBoatsBrt(int[] people, int limit) {
    Arrays.sort(people);
    int noOfBoats =0;
    int sum =0;
        for (int i = 0; i < people.length; i++) {
            sum+=people[i];
            if(sum == limit){
                noOfBoats++;
                sum=0;
            } else if (sum > limit) {
                sum-=people[i];
                noOfBoats++;
                sum = 0;
                i--;
            }
            else{
                if(i == people.length-1 ){
                    noOfBoats++;
                }
            }
        }
        return noOfBoats;
    }

    public static int numRescueBoatsOpt(int[] people, int limit) {
        Arrays.sort(people);
        int noOfBoats =0;
        int left =0;
        int right = people.length-1;
        while(left <= right){
            if(people[left] + people[right] <=limit ){
                left++;
            }
            right--;
            noOfBoats++;
        } return noOfBoats;
}

    public static int findContentChildren(int[] g, int[] s) {
        int maxCon  =0 ;
        int l =0, r =0;
        Arrays.sort(g);
        Arrays.sort(s);
        while(l<g.length && r<s.length){
            if(s[r] >=g[l]){
                maxCon++;
                l++;
            }
            r++;
        }
        return maxCon;
}
}