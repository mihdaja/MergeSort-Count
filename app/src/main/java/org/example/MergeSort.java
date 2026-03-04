package org.example;

import org.example.utils.ArrayUtils;

public class MergeSort {

  public static long countInversions(int[] arr) {
    if (arr == null || arr.length <= 1)
      return 0;
    long[] cnt = { 0 };
    sort(arr, 0, arr.length - 1, cnt);
    return cnt[0];
  }

  public static int[] sort(int[] arr, int l, int r, long[] cnt) {
    if (l > r)
      return new int[0];
    if (l == r) {
      return new int[] { arr[l] };
    }

    int m = l + (r - l) / 2;
    int[] left = sort(arr, l, m, cnt);
    int[] right = sort(arr, m + 1, r, cnt);

    return merge(left, right, cnt);
  }

  public static int[] merge(int[] arr1, int[] arr2, long[] cnt) {
    if (arr1 == null || arr1.length == 0)
      return arr2;
    if (arr2 == null || arr2.length == 0)
      return arr1;

    int[] merged = new int[arr1.length + arr2.length];
    int i = 0, j = 0, k = 0;

    while (i < arr1.length && j < arr2.length) {
      if (arr1[i] <= arr2[j]) {
        merged[k++] = arr1[i++];
      } else {
        cnt[0] += (arr1.length - i);
        merged[k++] = arr2[j++];
      }
    }

    while (i < arr1.length) {
      merged[k++] = arr1[i++];
    }
    while (j < arr2.length) {
      merged[k++] = arr2[j++];
    }

    return merged;
  }

  public static int[] merge(int[] arr1, int[] arr2) {
    return merge(arr1, arr2, new long[] { 0 });
  }
}
