package 蓝桥杯.堆;

import java.util.Arrays;

import static 蓝桥杯.堆.bigdump.swap;

public class bigdump2 {
    static void main() {
        int []arr={66,33,22, 13, 55, 66};
        heapsort(arr);
        System.out.println(Arrays.toString(arr));
    }
    public static void heapsort(int[]arr){
        if (arr==null||arr.length<2){
            return;
        }
        /*
        for(int i=0;i<arr.length;i++){
           heapinsert(arr,i);
        }
         */
        for (int i=arr.length/2-1;i>=0;i--){
            heapify(arr,i,arr.length);
        }
        int heapsize= arr.length;
        swap(arr,0,--heapsize);
        while(heapsize>0){
            heapify(arr,0,heapsize);
            swap(arr,0,--heapsize);
        }
    }
    public static void heapify(int[] arr,int index,int heapsize)/*向下调整*/ {
        int left=index*2+1;
        while(left<heapsize){
            int largest=left+1<heapsize && arr[left+1]>arr[left]?left+1:left;
            largest=arr[largest]>arr[index]?largest:index;
            if (largest==index){
                break;
            }else {
                swap(arr,largest,index);
                index=largest;
                left=index*2+1;
            }
        }
    }
    public static void heapInsert(int[] arr,int i)/*向上调整*/{
        while(arr[i]>arr[(i-1)/2]){
            swap(arr,i,(i-1)/2);
            i=(i-1)/2;
        }
    }
}