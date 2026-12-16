package homework.h12;

//base
//https://leetcode.com/problems/relative-sort-array/
import java.util.*;
public class T2 {
  public int[] relativeSortArray(int[] arr1, int[] arr2) {
        Arrays.sort(arr1);

        int[] result = new int[arr1.length];
        boolean[] used = new boolean[arr1.length];

        int index = 0;

        for (int num : arr2) {
            for (int i = 0; i < arr1.length; i++) {
                if (arr1[i] == num && !used[i]) {
                    result[index++] = num;
                    used[i] = true;
                }
            }
        }

        for (int i = 0; i < arr1.length; i++) {
            if (!used[i]) {
                result[index++] = arr1[i];
            }
        }

        return result;
}
