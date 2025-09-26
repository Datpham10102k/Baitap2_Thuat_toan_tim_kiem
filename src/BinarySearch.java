import java.util.Arrays;
import java.util.Scanner;

public class BinarySearch {
    public static int binarySearch(int[] array, int left, int right, int value) {
        if (left > right) {
            return -1;
        }
        int mid = (left + right) / 2;

        if (array[mid] == value) {
            return mid;
        }else if (array[mid] < value) {
            return binarySearch(array, mid + 1, right, value);
        }else  {
            return binarySearch(array, left, mid - 1, value);
        }
    }
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Nhập số lượng phần tử: ");
        int n = sc.nextInt();
        int[] array = new int[n];

        System.out.println("Nhập các phần tử: ");
        for (int i = 0; i < n; i++) {
            array[i] = sc.nextInt();
        }
        Arrays.sort(array);
        System.out.println("Mảng sau khi sắp xếp là: " + Arrays.toString(array));

        System.out.println("Nhập giá trị cần tìm: ");
        int value = sc.nextInt();

        int result = binarySearch(array, 0, array.length - 1, value);

        if  (result == -1) {
            System.out.println("Không tìm thấy " + value + " trong mảng.");
        }else {
            System.out.println("Tìm thấy " + value + " tại vị trí: " + result);
        }
    }
}
