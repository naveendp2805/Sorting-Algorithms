public class MergeSort {

    public static void mergeSort(int[] arr, int left, int right) {

        if(left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;

        mergeSort(arr, left, mid);
        mergeSort(arr, mid+1, right);
        merge(arr, left, mid, right);
    }

    private static void merge(int[] arr, int left, int mid, int right) {

        int[] temp = new int[right - left + 1];

        int i = left, j = mid + 1, x = 0;

        while(i <= mid && j <= right) {
            if(arr[i] < arr[j]) {
                temp[x++] = arr[i++];
            } else {
                temp[x++] = arr[j++];
            }
        }

        while(i <= mid) {
            temp[x++] = arr[i++];
        }

        while(j <= right) {
            temp[x++] = arr[j++];
        }

        for(int k=0; k<temp.length; k++) {
            arr[left + k] = temp[k];
        }
    }
}
