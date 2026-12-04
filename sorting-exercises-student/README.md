# UNIVERSITY OF MASSACHUSETTS AMHERST
## MANNING COLLEGE OF INFORMATION AND COMPUTER SCIENCE
### CICS 210 DATA STRUCTURES
**✦ PROGRAMMING ASSIGNMENT 12 – PA12 – SORTING EXERCISES ✦**

## Overview

As is required by state, federal, and international law, we studied mergesort and quicksort in lecture.

In this assignment, you'll extend the work we did in class. First, you'll perform a simple optimization on both mergesort and quicksort, by turning them into *hybrid* search algorithms. In particular, you'll have them switch over to insertion sort whenever their recursion brings them down to a small-enough (less than 10) subarray to sort. Then, you'll further optimize quicksort by having it choose a pivot at random, rather than always using the first element of the range being sorted. Finally, you'll use the partition method to implement quickselect, which locates the n-th element (in sorted order) of an array in O(n), rather than O(n log n), time.

This is relatively light assignment. But as usual, please don't wait until the last minute to start it!

We've provided a small set of unit tests to help with automated testing. But this is not a comprehensive set of tests! Gradescope has additional tests it will run that you don't have access to. You almost certainly will want to write a few additional tests to run locally, rather than repeatedly uploading to Gradescope.

## Goals

- Translate written descriptions of behavior into code.
- Demonstrate understanding of recursive sorting algorithms (merge/quicksort).
- Test code using unit tests.
- Develop new tests as necessary to verify program behavior.

## Downloading and importing the starter code

As in previous assignments, download and decompress the provided archive file containing the starter code. Then import it into Code in the same way; you should end up with a `sorting-exercises-student` project in the "Project Explorer".

## What to do

Fill in the methods!

### Sort sort sort

You should remember `insertionSort` from CICS 160 if you took it here. If not, take a look at one of many web resources such as [Wikipedia's explanation of insertion sort](https://en.wikipedia.org/wiki/Insertion_sort).

You can copy/paste mergesort and quicksort from lecture if you like, but they will require modifications to meet the requirements. In particular, `mergeSort` should now use `insertionSort` on arrays of length less than 10, as should `quickSort` on ranges of length less than 10. In the latter case, you'll need a special version of `insertionSort` that runs just on a range of an array and doesn't touch the rest of the array. Finally, `partition` should choose a pivot at random. You can either modify the algorithm to handle a pivot at an index other than zero (good luck!), or just swap the randomly-chosen pivot with the value at index zero and the go on with the implementation we used in class. Either will work.

Finally, implement `quickSelect`. 

### The idea behind quickselect

Sometimes you don't need to sort an array — you just want to find, say, the median, or the 10th-smallest value. Sorting the whole array to answer that question costs O(n log n), but quickselect can do it in O(n) expected time by being smarter about which work it skips.

The key idea comes from `partition`. After you call `partition(a, lo, hi)`, the pivot ends up at some index `p`, and you're guaranteed that:
- everything to the left of `p` (indices `lo` through `p-1`) is ≤ the pivot, and
- everything to the right of `p` (indices `p+1` through `hi-1`) is ≥ the pivot.

As we discussed in lecture, that means the pivot is sitting at exactly the position it would occupy in the fully-sorted array. 

So if you're looking for the k-th smallest element and `k == p`, you're done — that's your answer. If `k < p`, the k-th smallest must be somewhere to the *left* of the pivot, so you recurse *only* on `a[lo..p)`. If `k > p`, it must be to the *right*, so you recurse *only* on `a[p+1..hi)`.

Notice what's different from quicksort: you only recurse on *one* side, not both. Each call to `partition` eliminates roughly half the remaining candidates (on average), so the total work across all recursive calls is O(n) + O(n/2) + O(n/4) + … = O(n) expected.

The two `quickSelect` methods follow the same pattern as the two `quickSort` methods: the public one is a convenient entry point that sets up the full range, and the private recursive one does the real work on a sub-range. Use your already-implemented `partition` method — you don't need to reimplement it!

## Submitting the assignment

When you have completed the changes to your code, follow the same steps as from Assignment 01 to produce a `.zip` file, and upload it to Gradescope.

Remember, you can resubmit the assignment as many times as you want, until the deadline. If it turns out you missed something and your code doesn't pass 100% of the tests, you can keep working until it does.
