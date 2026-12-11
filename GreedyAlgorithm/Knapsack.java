import java.util.*;

public class Knapsack{
    public static void main(String[] args) {
        
        int val[] = {60,100,120};
        int weight[] = {10,20,30};
        int w = 50;

        double ratio[][] = new double[val.length][2];
        //0th col -> index, 1st col -> ratio

        for(int i=0; i<val.length; i++) {
            ratio[i][0] = i;
            ratio[i][1] = val[i]/(double)weight[i];
        }
        // ascending order sort
        Arrays.sort(ratio, Comparator.comparingDouble(o -> o[1]));

        int capacity = w;
        int finalValue = 0;
        for(int i=ratio.length-1; i>=0; i--){
            int idx = (int)ratio[i][0];
            if(capacity >= weight[idx]){ //including full item
                finalValue += val[idx];
                capacity -= weight[idx];
            }else{
                finalValue += (ratio[i][1] * capacity); // including fraction item
                capacity = 0;
                break;
            }

        }
        System.out.println(finalValue);
    }
}