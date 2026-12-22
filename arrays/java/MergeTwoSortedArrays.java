// Given two sorted arrays of integers,merge them into a single sorted array.
// The resulting array must contain all elements from both input arrays
// in ascending order,including duplicates.

public class MergeTwoSortedArrays {
    public static void main(String[] args) {
        int[] firstArray = { 1, 10, 11 };
        int[] secondArray = { 2, 3, 4 };
        int[] arrayFinal = mergeSortedArrays(firstArray, secondArray);
        printArray(arrayFinal);
    }

    public static int[] mergeSortedArrays(int[] firstArray, int[] secondArray) {
        int[] mergedArray = new int[firstArray.length + secondArray.length];
        int indexOne = 0;
        int indexTwo = 0;

        for (int mergedIndex = 0; mergedIndex < mergedArray.length; mergedIndex++) {

            if (indexOne < firstArray.length && indexTwo < secondArray.length) {
                if (firstArray[indexOne] <= secondArray[indexTwo]) {
                    mergedArray[mergedIndex] = firstArray[indexOne];
                    indexOne++;
                } else {
                    mergedArray[mergedIndex] = secondArray[indexTwo];
                    indexTwo++;
                }
            } else {
                if (indexOne < firstArray.length && indexTwo == secondArray.length) {
                    mergedArray[mergedIndex] = firstArray[indexOne];
                    indexOne++;
                } else {
                    mergedArray[mergedIndex] = secondArray[indexTwo];
                    indexTwo++;
                }
            }
        }
        return mergedArray;
    }

    public static void printArray(int[] array) {
        for (int number : array) {
            System.out.println(number);
        }
    }
}
