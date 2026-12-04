/*
 * Copyright 2026 Marc Liberatore.
 */

package sorting;

import java.util.Arrays;
import java.util.Random;

public class SortingExercises {

    private static final Random RANDOM = new Random();

    /**
     * Swap the values at a[i] and a[j].
     */
    static void swap(double[] a, int i, int j) {
        double t = a[i];
        a[i] = a[j];
        a[j] = t;
    }

    /**
     * Perform an in-place insertion sort on the array a.
     * The array will be in ascending order (least-to-greatest) after sorting.
     */
    static void insertionSort(double[] a) {
        for (int i = 1; i < a.length; i++) {
            for (int j = i; (j > 0 && a[j - 1] > a[j]); j--) {
                swap(a, j, j - 1);
            }
        }
    }

    /**
     * Perform an in-place insertion sort of the range start (inclusive) 
     * through end (exclusive) on array a.
     * The array will be in ascending order (least-to-greatest) after sorting.
     */
    static void insertionSort(double[] a, int start, int end) {
        for (int i = start + 1; i < end; i++) {
            for (int j = i; j > start && a[j - 1] > a[j]; j--) {
                swap(a, j, j - 1);
            }
        }
    }

    /**
     * Perform a destructive mergesort on the array a.
     * The array will be in ascending order (least-to-greatest) after sorting; the original
     * values will be overwritten.
     * Additional array space will be allocated by this method.
     * 
     * For efficiency, this method will *insertion sort* any array of length less than 10.
     */
    public static void mergeSort(double[] a) {
        if (a.length < 10) {
            insertionSort(a);
            return;
        }
        int mid = a.length / 2;
        double[] l = Arrays.copyOfRange(a, 0, mid);
        double[] r = Arrays.copyOfRange(a, mid, a.length);
        mergeSort(l);
        mergeSort(r);
        merge(a, l, r);
    }

    /**
     * Merge the sorted arrays l and r into the array a (overwriting its previous contents).
     */
    static void merge(double[] a, double[] l, double[] r) {
        int i = 0, j = 0, k = 0;
        while (i < l.length && j < r.length) {
            if (l[i] <= r[j]) {
                a[k++] = l[i++];
            } else {
                a[k++] = r[j++];
            }
        }
        while (i < l.length) {
            a[k++] = l[i++];
        }
        while (j < r.length) {
            a[k++] = r[j++];
        }
    }

    /**
     * Perform an in-place quicksort on the array a.
     */
    static void quickSort(double[] a) {
        quickSort(a, 0, a.length);
    }

    /**
     * Perform an in-place quicksort on the range i (inclusive) to j 
     * (exclusive) of the array a.
     * 
     * For efficiency, this method will *insertion sort* any range of 
     * length less than 10.
     */
    static void quickSort(double[] a, int i, int j) {
        if (j - i < 10) {
            insertionSort(a, i, j);
            return;
        }
        int p = partition(a, i, j);
        quickSort(a, i, p);
        quickSort(a, p + 1, j);
    }

    /**
     * Perform an in-place partition on the  range i (inclusive) to j 
     * (exclusive) of the array a, returning the index of the pivot
     * after partitioning.
     * 
     * To cut down on worst case choices, this method will chose the 
     * pivot value at random from among the values in the range.
     * 
     * @return the index of the pivot after the partition
     */
    static int partition(double[] a, int i, int j) {
        // choose a random pivot and park it at the front of the range
        int r = i + RANDOM.nextInt(j - i);
        swap(a, i, r);
        double pivot = a[i];

        // invariant: a[i+1 .. store) < pivot, a[store .. k) >= pivot
        int store = i + 1;
        for (int k = i + 1; k < j; k++) {
            if (a[k] < pivot) {
                swap(a, k, store);
                store++;
            }
        }
        // move the pivot into its final position
        swap(a, i, store - 1);
        return store - 1;
    }

    /**
     * Return the k-th smallest element of the array a (0-indexed: k=0 returns
     * the minimum, k=a.length-1 returns the maximum).
     *
     * This method may rearrange the elements of a; if the original order
     * matters, copy the array before calling this method.
     *
     * This method should run in O(n) expected time using a partitioning
     * strategy similar to quicksort. It should NOT fully sort the array.
     *
     * @param a the array to select from; its contents may be rearranged
     * @param k the zero-based rank of the element to return (0 = smallest)
     * @return the k-th smallest value in a
     * @throws IllegalArgumentException if k &lt; 0 or k &gt;= a.length
     */
    static double quickSelect(double[] a, int k) {
        if (k < 0 || k >= a.length) {
            throw new IllegalArgumentException("k out of range");
        }
        return quickSelect(a, k, 0, a.length);
    }

    /**
     * Return the k-th smallest element in the range lo (inclusive) to hi
     * (exclusive) of the array a, using partitioning.
     *
     * @param a  the array
     * @param k  the zero-based rank of the desired element within the full array
     * @param lo the start of the current range (inclusive)
     * @param hi the end of the current range (exclusive)
     * @return the k-th smallest value in a[lo..hi)
     */
    static double quickSelect(double[] a, int k, int lo, int hi) {
        // iterate rather than recurse: only one side ever needs to be searched
        while (true) {
            int p = partition(a, lo, hi);
            if (k == p) {
                return a[p];
            } else if (k < p) {
                hi = p;
            } else {
                lo = p + 1;
            }
        }
    }
}