public class selection {
    public static void selectionShort(int numbers[]) {
        int n = numbers.length;
        for (int i = 0; i < n-1; i++) {
            int minNo =i;
            for (int j = i+1; j < n; j++) {
               if(numbers[minNo] > numbers[j]) {
                    minNo=j;    
                }
            }
            // Swap the found minimum element with the first element
            
            int temp = numbers[minNo];
            numbers[minNo]=numbers[i];
            numbers[i]=temp;
        }
        
    }
    public static void main(String[] args) {
        int numbers[]={4,5,2,7,1};
        selectionShort(numbers);
        for(int i=0;i<numbers.length;i++){
            System.out.print(numbers[i]+" ");
        }

    }
}
