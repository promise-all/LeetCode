package cn.magicalgirls.up100.up10;

import java.util.Arrays;

/**
 * 给定一个整数数组 nums 和一个整数目标值 target，请你在该数组中找出 和为目标值 target  的那 两个 整数，并返回它们的数组下标。
 * 你可以假设每种输入只会对应一个答案，并且你不能使用两次相同的元素。
 * 你可以按任意顺序返回答案。
 */
public class Question0001 {
    public static void main(String[] args) {
        Question0001 obj = new Question0001();
        int[] ints = obj.twoSum(new int[]{3, 2, 4}, 6);
        System.out.println("1");
    }

    public int[] twoSum(int[] nums, int target) {
        return method1(nums, target);
    }

    /**
     * 排序法
     */
    private int[] method1(int[] nums, int target) {
        if (nums.length == 2) {
            return new int[]{0, 1};
        }

        int[] copy = Arrays.copyOf(nums, nums.length);
        Arrays.sort(copy);
        int left = 0, right = copy.length - 1;
        while (right > left) {
            if (copy[right] + copy[left] == target) {
                break;
            } else if (copy[right] + copy[left] < target) {
                left ++;
            } else {
                right --;
            }
        }

        int[] res = new int[2];
        for (int i = 0, j = nums.length - 1, count = 0; count < 2; i++, j --) {
            if (nums[i] == copy[left]) {
                res[0] = i;
                break;
            }
        }
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] == copy[right] && i != res[0]) {
                res[1] = i;
                break;
            }
        }
        return res;
    }

    /**
     * copy数组排序。但保存的下标
     */
    private int[] method2(int[] nums, int target) {
        if (nums.length == 2) {
            return new int[]{0, 1};
        }

        int[] copy = new int[nums.length];
        int left = 0, right = copy.length - 1;
        while (right > left) {
            if (nums[copy[left]] + nums[copy[right]] == target) {
                break;
            } else if (nums[copy[left]] + nums[copy[right]] < target) {
                left ++;
            } else {
                right --;
            }
        }
        return new int[]{copy[left], copy[right]};
    }
}