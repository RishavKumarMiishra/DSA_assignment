public class BinarySearchOnRotatedSortedArray {
    public static void main(String[] ar) {
        BinarySearchOnRotatedSortedArray b = new BinarySearchOnRotatedSortedArray();
        System.out.println(b.findElement(new int[]{4, 5, 6, 7, 0, 1, 2}, 1));
    }

    public int findElement(int[] arr, int target) {
        int n = arr.length;
        int l =0;
        int r = n-1;

        while (l <= r) {
            int mid =(l+r)/2;
            System.out.println(mid);
            if (arr[mid] == target) return mid;
            if (arr[l] <= arr[mid]) {
                if (target <= arr[mid] && target >= arr[l]) {
                    r = mid-1;
                } else {
                    l = mid+1;
                    System.out.println(l);
                }
            } else {
                if (target >= arr[mid] && target <= arr[r]) {
                    l = mid+1;
                } else {
                    r = mid-1;
                }
            }
        }
        return -1;
    }
}
