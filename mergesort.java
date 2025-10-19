public class mergesort {

    public static void conquer(int arr[], int si, int mid, int ei) {
        int merge[] = new int[ei - si + 1];

        int idx1 = si;        // Pointer for left half
        int idx2 = mid + 1;   // Pointer for right half
        int x = 0;            // Pointer for merge[]
                
        while (idx1 <= mid && idx2 <= ei) {
            if (arr[idx1] <= arr[idx2]) {
                merge[x] = arr[idx1];
                x = x + 1;
                idx1 = idx1 + 1;
            } else {
                merge[x] = arr[idx2];
                x = x + 1;
                idx2 = idx2 + 1;
            }
        }

        while (idx1 <= mid) {
            merge[x] = arr[idx1];
            x = x + 1;
            idx1 = idx1 + 1;
        }

        while (idx2 <= ei) {   
            merge[x] = arr[idx2];
            x = x + 1;
            idx2 = idx2 + 1;
        }

        // Copy merged elements back to original array
        int i = 0;
        int j = si;
        while (i < merge.length) {
            arr[j] = merge[i];
            i = i + 1;
            j = j + 1;
        }
    }
 
    public static void divide(int arr[], int si, int ei) {
        if (si >= ei) {
            return;
        }

        int mid = si + (ei - si) / 2;

        divide(arr, si, mid);
        divide(arr, mid + 1, ei);
        conquer(arr, si, mid, ei);
    }

    public static void main(String args[]) {
        int arr[] = {6, 3, 9, 5, 2, 8};
        int n = arr.length;

        divide(arr, 0, n - 1);

        System.out.println("Sorted array:");
        int i = 0;
        while (i < n) {
            System.out.print(arr[i] + " ");
            i = i + 1;
        }
    }
}

