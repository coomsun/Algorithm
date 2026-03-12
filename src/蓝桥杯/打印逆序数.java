package 蓝桥杯;

public class 打印逆序数 {
    public static void main(String[] args) {
        int []record={3,2,1};
        System.out.print("逆序数对有"+sm(record)+"分别是");
        
    }
    public static int sm(int[] record) {
        int n=record.length;
        int[] arr={0};
        if(n<2){
            return arr[0];
        }
        sort(record,0,n-1,arr);
        return arr[0];
    }
    public static void sort(int[] record,int l,int r,int[] arr){
        int mid=l+((r-l)>>1);
        if(l==r){
            return;
        }
        sort(record,l,mid,arr);
        sort(record,mid+1,r,arr);
        merge(arr,l,r,mid,record);
    }
    public static void merge(int[] arr,int l ,int r,int mid,int[] record){
        int p1=l;
        int[] s=new int[r-l+1];
        int p2=mid+1;
        int i=0;
        while(p1<=mid&&p2<=r){
            arr[0]+=record[p1]>record[p2]?mid-p1+1:0;
            s[i++]=record[p1]<=record[p2]?record[p1++]:record[p2++];
        }
        while(p1<=mid){
            s[i++]=record[p1++];
        }
        while(p2<=r){
            s[i++]=record[p2++];
        }
        for(int m=0;m<s.length;m++){
            record[l+m]=s[m];
        }
    }
}
