package array;

public class rainWater {

    public static void rainWater(int hight[]) {
        //calculate left max boundary
        int n=hight.length;
        int lmax[]=new int[n];
        lmax[0]=hight[0];
        for (int i = 1; i < lmax.length; i++) {
            lmax[i]=Math.max(hight[i], lmax[i-1]);
        }
        //calculate rihght max boundary
        int rMax[]= new int[n];
        rMax[n-1]=hight[n-1];
        for (int i =n-2; i >= 0; i--) {
            rMax[i]=Math.max(hight[i], rMax[i+1]);
            
        }

        int trappedWater=0;
        //loop
        for (int i = 0; i <n; i++) {
            //min boundary
            int waterLevel = Math.min(lmax[i], rMax[i]); 
            trappedWater+=(waterLevel-hight[i]);
        }
        System.out.println("the amount of water that store is : "+trappedWater);
    }
    
    public static void main(String[] args) {
        int hight[] = {4,2,0,6,3,2,5};
        rainWater(hight);

    }
    
}
