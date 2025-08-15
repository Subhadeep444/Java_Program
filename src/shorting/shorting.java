public class shorting {

    public static void insertionShort(int arr[]) {
        int n=arr.length;
        for (int i = 1; i < n; i++) {
            int key=arr[i];
            for (int j =i-1 ; j >=0; j--) {
                if(key < arr[j]){
                  int temp = arr[j];
                    arr[j] = key;
                    key = temp;
                }
            }
        }

        
    }
    public static void main(String[] args) {
        int arr[]={5,4,6,1};

        insertionShort(arr);
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]+" ");

       
        }
    }
}
